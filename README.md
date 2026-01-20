## Application Compteur de soutiens aux paysans**

L'objectif de cette application est de compter de manière fiable le nombre de
soutiens aux paysans au niveau national, ainsi que par région, département et 
commune française.

Lors de l'inscription, l'application génère un identifiant unique (UUID).

Même si on désinstalle et reinstalle l'application, l'application retrouve cet
 UUID empêchant ainsi de s'inscrire plusieurs fois avec le même équipement.

Les données de location GPS (longitude et latitude) sont transmises avec cet
UUID à un serveur qui enregistre l'inscription (le code source disponible).

Pour localiser la commune, l'application utilise les données Open Street Map.

Les données stockées par le serveur (UUID et position GPS) sont complètement 
anonymes. Vous pouvez refuser de transmettre votre position GPS, auquel cas 
le serveur enregistre le soutien en "Position inconnue". Les soutiens depuis
l'étranger sont enregistrés en "Hors France et DOM/TOM".

L'application est diffusée en licence GPLv3 et le code source est disponible
sur GitHub, vous êtes invité à contribuer au projet !

https://github.com/alex-guy/CompteurSoutienPaysans
