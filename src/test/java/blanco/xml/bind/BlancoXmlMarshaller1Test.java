/*
 * blanco Framework
 * Copyright (C) 2004-2009 IGA Tosiki
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 */
/*******************************************************************************
 * Copyright (c) 2009 IGA Tosiki, NTT DATA BUSINESS BRAINS Corp.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    IGA Tosiki (NTT DATA BUSINESS BRAINS Corp.) - initial API and implementation
 *******************************************************************************/
package blanco.xml.bind;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import org.junit.jupiter.api.Test;
import org.xmlunit.builder.DiffBuilder;
import org.xmlunit.builder.Input;
import org.xmlunit.diff.Diff;

import blanco.xml.bind.valueobject.BlancoXmlDocument;

import static org.junit.jupiter.api.Assertions.*;

public class BlancoXmlMarshaller1Test {
    private static final String TARGET = "src/test/resources/samples/pom.xml";

    @Test
    public void testParse() throws Exception {
        final BlancoXmlDocument document = new BlancoXmlUnmarshaller()
                .unmarshal(new File(TARGET));

        if (document.getLocator() != null) {
            System.out.println(document.getLocator());
        }

        System.out.println(document);

        new File("./tmp").mkdirs();
        final File actualFile = new File("./tmp/BlancoXmlMarshaller1Test.xml");
        try (final OutputStream outStream = new FileOutputStream(actualFile)) {
            new BlancoXmlMarshaller().marshal(document, outStream);
            outStream.flush();
        }

        // ここから検証
        final String resourcePath = "/expected/" + actualFile.getName();
        try (final InputStream expectedStream = getClass().getResourceAsStream(resourcePath)) {
            assertNotNull(expectedStream, "期待値ファイルが見つかりません: " + resourcePath);

            final Diff diff = DiffBuilder.compare(Input.fromStream(expectedStream))
                    .withTest(Input.fromFile(actualFile))
                    .ignoreWhitespace()   // SAX書き出しによるインデント・改行の差異を無視
                    .ignoreComments()     // コメントの差異を無視（厳密に比較したい場合は削除）
                    .checkForIdentical()  // 論理構造・属性・値が完全に一致するか検証
                    .build();

            // 差分がある場合、具体的な箇所をメッセージに出力して失敗させる
            assertFalse(diff.hasDifferences(), () -> "XMLの論理構造が一致しません: pom.xml を書き換えた場合は test/resources/expeted ファイルを更新してください :\n" + diff.toString());
        }

    }
}
