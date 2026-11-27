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
import java.io.InputStream;

import org.junit.jupiter.api.Test;

import blanco.xml.bind.valueobject.BlancoXmlAttribute;
import blanco.xml.bind.valueobject.BlancoXmlCharacters;
import blanco.xml.bind.valueobject.BlancoXmlDocument;
import blanco.xml.bind.valueobject.BlancoXmlElement;
import org.xmlunit.builder.DiffBuilder;
import org.xmlunit.builder.Input;
import org.xmlunit.diff.Diff;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BlancoXmlMarshaller3Test {
    /**
     * A quick test showed that the limit was about 80,000 with the default value of Eclipse 3.1.1. <br>
     * May 3rd, 2006: The size of the XML file is 6,617,914 bytes (based on JDK 1.4.2).
     */
    private static final int COUNT = 80000;

    // private static final int COUNT = 10;

    @Test
    public void testParse() throws Exception {
        BlancoXmlDocument document = new BlancoXmlDocument();

        final BlancoXmlElement element = new BlancoXmlElement();
        element.setQName("RootElement");
        document.getChildNodes().add(element);

        final BlancoXmlAttribute attr = new BlancoXmlAttribute();
        element.getAtts().add(attr);
        attr.setQName("abc");
        attr.setValue("Huge data testing");
        attr.setType("CDATA");

        final BlancoXmlElement element2 = new BlancoXmlElement();
        element.getChildNodes().add(element2);
        element2.setQName("ITEMS");

        final BlancoXmlCharacters characters = new BlancoXmlCharacters();
        characters.setValue("This is a value.");

        element2.getChildNodes().add(characters);

        for (int index = 0; index < COUNT; index++) {
            final BlancoXmlElement elementChild = new BlancoXmlElement();
            element2.getChildNodes().add(elementChild);
            elementChild.setQName("ITEM");

            final BlancoXmlAttribute attrChild = new BlancoXmlAttribute();
            elementChild.getAtts().add(attrChild);
            attrChild.setQName("index");
            attrChild.setValue("" + index);

            final BlancoXmlCharacters charactersChild = new BlancoXmlCharacters();
            charactersChild.setValue("This is the " + index + "th data out of a large amount of data.");
            elementChild.getChildNodes().add(charactersChild);
        }

        System.out.println("Data structure construction completed.");

        new File("./tmp").mkdirs();
        final File actualFile = new File("./tmp/BlancoXmlMarshaller3Test.xml");
        new BlancoXmlMarshaller().marshal(document, actualFile);

        System.out.println("Data structure saving completed.");

        // Previous information will be discarded.
        document = null;

        // Note that detailed data is given when reading, so even if you can write, you may not be able to read.

        @SuppressWarnings("unused")
        final BlancoXmlDocument documentRead = new BlancoXmlUnmarshaller()
                .unmarshal(new File("./tmp/BlancoXmlMarshaller3Test.xml"));
        // System.out.println(documentRead);

        System.out.println("Data structure reading completed.");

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
            assertFalse(diff.hasDifferences(), () -> "XMLの論理構造が一致しません:\n" + diff.toString());
        }

    }
}
