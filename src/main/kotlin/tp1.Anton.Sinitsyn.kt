
fun main() {

    val produits = mutableListOf<String>()
    val prixs  = mutableListOf<Double>()
    val quantites = mutableListOf<Int>()


    while(true) {
        println("Entrez le nom du produit (ou 'Q'/'q' pour quitter)")
        val produit = readlnOrNull()?.trim()?:""


        if (produit == "Q") break
        if (produit == "q") break
        if (produit =="")continue
        produits.add(produit)


        println("Entrez le prix unitaire:")
        var prix: Double? = null
        while (prix == null || prix == 0.0) {
            prix = readln().toDoubleOrNull()
            if (prix == null || prix == 0.0) {
                println("Entrez le prix unitaire:")

            }


        }
        prixs.add(prix)



        println("Entrez la quantite:")
        var qt: Int? = null
        while (qt == null || qt == 0) {
            qt = readln().toIntOrNull()
            if (qt == null || qt == 0) {
                println("Entrez le quantite:")

            }

        }
        quantites.add(qt)

    }
    println("Entrez votre  statut de membre:")
    val statusmembre = readlnOrNull()?.lowercase()
    println("Entrez votre code promo:")
    val promo = readlnOrNull()?.uppercase()

    println(" =========================")
    println("RECU DE TRANSACTION")
    println(" =========================")
    println("ARTICLES DU PANIER")
    for (i in produits.indices)
        println("${produits[i]} (Qte:${quantites[i]}):  ${"%.2f".format(prixs[i])} $")


    println("=========================")
    var total=0.0
    for (i in produits.indices) {
        total += prixs[i] * quantites[i]
    }
    println("SOUS-TOTAL :${"%.2f".format(total)} $ ")

    //RABAIS MEMBRE


    val rabais =when (statusmembre) {
        "or" -> 15
        "argent" -> 10
        "bronze" -> 5
        else -> 0
    }
    val rabaismembre= total * (rabais/100.0)
    println("Rabais membre:-($statusmembre$rabais%) ${"%.2f".format(rabaismembre)} $ ")

    //RABAIS CODE PROMO
    var promorabais=0.00
    if (promo == "KOTLIN25"){ promorabais+=10.00}
    if (promo == "KOTLIN25") {
        println("Rabais Promo:KOTLIN25:-10,00$") } //rabais 10$ avec promocode
    else println("Rabais Promo:0,00$")


    var specialarticles=0.0
    for(i in produits.indices){
        if (produits[i].uppercase().contains("PROMO"))
        {specialarticles+=prixs[i]*0.1*quantites[i]}}
    println("Rabais special articles:- ${"%.2f".format(specialarticles)}$")//10% rabais aux articles qui contiennent mot"promo".

    println("=========================")

    val totalfinal =total-rabaismembre-specialarticles-promorabais
    println("TOTAL APRES RABAIS:${"%.2f".format(totalfinal)} $")
    println("=========================")
    println("TOTAL TAXABLE: ${"%.2f".format(totalfinal)} $")
    val tps =totalfinal*0.05
    val tvq =totalfinal*0.09975
    val totaltpstvq=totalfinal+tps+tvq
    println("TPS(5.0%):${"%.2f".format(tps)} $")
    println("TVQ(9.975%):${"%.2f".format(tvq)} $")
    println("=========================")
    println(" TOTAL FINAL:${"%.2f".format(totaltpstvq)}% $")
    println("=========================")
    println("Analyse de la commande :")


    val pairimpair=quantites.sum()
    when (pairimpair%2) {
        0 -> println("Nombre d'articles:$pairimpair pair")
        1 -> println("Nombre d'articles:$pairimpair impair")

    }
    if (totaltpstvq<250)
    {println("Merci pour votre commande!")}
    else {println("Recevez 10% de rabais (avec la facture) sur 1 article lors du votre prochaine visite.")}

}


