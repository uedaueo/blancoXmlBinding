package blanco.xml.bind.valueobject;

/**
 * SAXイベントのうち prefixMappingを記憶します。このクラスは XML/バリューオブジェクトマッピング (X/Oマッピング) blancoXmlBinding の一部です。
 */
public class BlancoXmlPrefixMapping {
    /**
     * 例: rdf
     *
     * フィールド: [prefix]。
     * デフォルト: [&quot;&quot;]。
     */
    private String fPrefix = "";

    /**
     * 例: http://www.w3.org/1999/02/22-rdf-syntax-ns#
     *
     * フィールド: [uri]。
     */
    private String fUri;

    /**
     * フィールド [prefix] の値を設定します。
     *
     * フィールドの説明: [例: rdf]。
     *
     * @param argPrefix フィールド[prefix]に設定する値。
     */
    public void setPrefix(final String argPrefix) {
        fPrefix = argPrefix;
    }

    /**
     * フィールド [prefix] の値を取得します。
     *
     * フィールドの説明: [例: rdf]。
     * デフォルト: [&quot;&quot;]。
     *
     * @return フィールド[prefix]から取得した値。
     */
    public String getPrefix() {
        return fPrefix;
    }

    /**
     * フィールド [uri] の値を設定します。
     *
     * フィールドの説明: [例: http://www.w3.org/1999/02/22-rdf-syntax-ns#]。
     *
     * @param argUri フィールド[uri]に設定する値。
     */
    public void setUri(final String argUri) {
        fUri = argUri;
    }

    /**
     * フィールド [uri] の値を取得します。
     *
     * フィールドの説明: [例: http://www.w3.org/1999/02/22-rdf-syntax-ns#]。
     *
     * @return フィールド[uri]から取得した値。
     */
    public String getUri() {
        return fUri;
    }

    /**
     * Gets the string representation of this value object.
     *
     * <P>Precautions for use</P>
     * <UL>
     * <LI>Only the shallow range of the object will be subject to the stringification process.
     * <LI>Do not use this method if the object has a circular reference.
     * </UL>
     *
     * @return String representation of a value object.
     */
    @Override
    public String toString() {
        final StringBuffer buf = new StringBuffer();
        buf.append("blanco.xml.bind.valueobject.BlancoXmlPrefixMapping[");
        buf.append("prefix=" + fPrefix);
        buf.append(",uri=" + fUri);
        buf.append("]");
        return buf.toString();
    }

    /**
     * Copies this value object to the specified target.
     *
     * <P>Cautions for use</P>
     * <UL>
     * <LI>Only the shallow range of the object will be subject to the copying process.
     * <LI>Do not use this method if the object has a circular reference.
     * </UL>
     *
     * @param target target value object.
     */
    public void copyTo(final BlancoXmlPrefixMapping target) {
        if (target == null) {
            throw new IllegalArgumentException("Bug: BlancoXmlPrefixMapping#copyTo(target): argument 'target' is null");
        }

        // No needs to copy parent class.

        // Name: fPrefix
        // Type: java.lang.String
        target.fPrefix = this.fPrefix;
        // Name: fUri
        // Type: java.lang.String
        target.fUri = this.fUri;
    }
}
