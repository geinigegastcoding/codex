# Kerstactie SGL — ontwerp- en embedcontrole

final result: blocked

De gekozen visuele referentie is `projecten/kerstactie-sgl/ontwerp/concept-typografie.png`. Het gegenereerde bestand `projecten/kerstactie-sgl/jouwweb-embed.html` is zelfstandig gerenderd en vergeleken op 1200 en 390 CSS-pixels. GPT-6.1 Sol beoordeelde de totale versie met 8,5/10 en vond geen nieuwe wezenlijke problemen. De uitvoering is niet op exact dezelfde pixelafmetingen naast de referentie geplaatst; hiermee is geen volledige één-op-één-ontwerpvalidatie bewezen.

Een aanvullende simulatie laadde de drie openbare stylesheets van de bestaande kerstactiesite met nagebootste containerstructuur. Acht gemeten tekstonderdelen hadden daarna dezelfde letterfamilie, grootte, regelhoogte, kleur, marges en breedte als de zelfstandige render. Dit bewijst niet dat alle stijlen of omstandigheden in de echte JouwWeb-editor identiek werken.

Gecontroleerd: 320 en 390 pixels met normale en dubbele ingestelde tekstgrootte, geopende FAQ-antwoorden, beperkte DOM-meting van horizontale uitloop, aparte renders van locaties, FAQ en footer, zichtbaarheid van de springlink en de FAQ-iconen, programmagestuurde focus en FAQ-open/dicht, sneeuw aan/uit bij gesimuleerde scroll en verminderde beweging, en HTTP 200 op de twee winkelpagina's en de schoolpagina. De controle van het codeblok (`python projecten/kerstactie-sgl/test-jouwweb.py`) slaagt.

Beperkingen: niet in de echte JouwWeb-editor geplaatst; geen echte toetsenbord- of schermlezertest; de gebruikte renderer accepteert geen `vh`, zodat uitsluitend in de tijdelijke renderkopieën de sneeuwvalafstand `105vh` door `850px` is vervangen. Langere renders werden bij 4000 pixels afgeknipt, maar locaties, FAQ en footer zijn apart weergegeven. De blijvende code behoudt `105vh`. JouwWeb-ondersteuning voor de volledige grootte van het codeblok en eventueel sanitizen van code zijn niet geverifieerd.

Aanvullende contrastmeting: in renders op 390 en 1200 pixels gaf de berekening op basis van tekstkleur en dichtstbijzijnde ondoorzichtige CSS-achtergrond geen tekstcombinaties onder 4,5:1 (of 3:1 voor grote tekst). Dit is geen volledige toegankelijkheidsaudit en houdt niet overal rekening met afbeeldingen; de achtergrond onder de hero-kop is apart steekproefsgewijs gemeten.
