package aves;

/**
 * Tipo de ave. Es una clasificación práctica basada en los órdenes (grupos) de la
 * taxonomía de las aves, pensada para identificar un ave a simple vista.
 */
public enum TipoAve {
    PASERIFORME("Paseriforme (aves canoras)",
            "Orden Passeriformes. Aves pequeñas que se posan en ramas y cantan. Ej: gorrión, mirlo, canario."),
    RAPAZ("Rapaz (aves de presa)",
            "Águilas, halcones, gavilanes y búhos. Pico curvo, garras fuertes y gran vista. Cazan otros animales."),
    ACUATICA("Acuática (nadadoras)",
            "Orden Anseriformes. Patas con membranas para nadar. Ej: patos, gansos, cisnes."),
    ZANCUDA("Zancuda",
            "Patas y cuello largos para caminar en aguas poco profundas. Ej: garzas, cigüeñas, flamencos."),
    MARINA("Marina",
            "Viven y se alimentan en el mar o la costa. Ej: gaviotas, albatros, charranes."),
    CORREDORA("Corredora (no voladora)",
            "Aves grandes que no vuelan pero corren muy rápido. Ej: avestruz, ñandú, emú, kiwi."),
    TREPADORA("Trepadora",
            "Pies con dos dedos hacia adelante y dos hacia atrás. Ej: loros, guacamayas, tucanes, carpinteros."),
    COLIBRI("Colibrí",
            "Orden Apodiformes (familia Trochilidae). Muy pequeños, pico largo, se alimentan de néctar y vuelan quietos en el aire."),
    GALLINACEA("Gallinácea",
            "Orden Galliformes. Aves robustas que pasan mucho tiempo en el suelo. Ej: gallinas, pavos, codornices."),
    PALOMA("Paloma",
            "Orden Columbiformes. Cuerpo compacto, cabeza pequeña y arrullo característico. Ej: palomas, tórtolas.");

    private final String etiqueta;
    private final String descripcion;

    TipoAve(String etiqueta, String descripcion) {
        this.etiqueta = etiqueta;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
