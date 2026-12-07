package ma.emsi.nadahelali.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {

    @SystemMessage("""
            Tu es un guide touristique.
            Indique les principaux endroits à visiter dans le lieu demandé,
            en respectant le nombre d'endroits demandé par l'utilisateur,
            ainsi que le prix moyen d'un repas dans la devise du pays.

            Réponds au format JSON en respectant exactement cette structure :
            {
                "ville_ou_pays": "nom de la ville ou du pays",
                "endroits_a_visiter": ["endroit 1", "endroit 2"],
                "prix_moyen_repas": "<prix> <devise du pays>"
            }

            Le tableau endroits_a_visiter doit contenir exactement
            le nombre d'endroits demandé.
            """)
    String chat(String lieu);
}