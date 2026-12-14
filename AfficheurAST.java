public class AfficheurAST {
    // a mettre dans main si ça marche pas cette classe //AfficheurAST.afficher(racine, "");
    public static void afficher(SimpleNode noeud, String prefixe) {

        Object valeur = noeud.jjtGetValue();

        System.out.println(
            prefixe + noeud
            + (valeur != null ? " : " + valeur : "")
        );

        for (int i = 0; i < noeud.jjtGetNumChildren(); i++) {

            SimpleNode enfant =
                (SimpleNode) noeud.jjtGetChild(i);

            afficher(enfant, prefixe + "  ");
        }
    }
}