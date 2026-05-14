package com.shilpakala.showcase.utils

import com.shilpakala.showcase.models.Artwork
import com.shilpakala.showcase.models.HeritageStyle
import com.shilpakala.showcase.models.TimelineStep

object DataProvider {

    fun getArtworks(): List<Artwork> = listOf(
        Artwork(
            id = 1,
            title = "Nataraja — Lord of Dance",
            description = "An exquisite Chola-style Nataraja carved from black granite. Each ring of flames took over 80 hours of meticulous chiselling. The piece captures divine cosmic energy frozen in stone.",
            artistName = "Raju Shilpi",
            carvingStyle = "Chola Style",
            material = "Black Granite",
            dimensions = "24\" × 18\" × 8\"",
            price = "₹1,85,000",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/Shiva_as_the_Lord_of_Dance_LACMA_edit.jpg/800px-Shiva_as_the_Lord_of_Dance_LACMA_edit.jpg",
            isAvailable = true
        ),
        Artwork(
            id = 2,
            title = "Hoysala Bracket Figure",
            description = "A feminine bracket figure in the classic Hoysala style — intricate jewelry, flowing garments, and the signature star-shaped base. Carved from Chloritic schist (soapstone), the traditional Hoysala medium.",
            artistName = "Venkatesh Rao",
            carvingStyle = "Hoysala Style",
            material = "Soapstone (Chloritic Schist)",
            dimensions = "18\" × 10\" × 6\"",
            price = "₹2,40,000",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2c/Hoysala_architecture_belur.jpg/800px-Hoysala_architecture_belur.jpg",
            isAvailable = true
        ),
        Artwork(
            id = 3,
            title = "Ganesha — Remover of Obstacles",
            description = "A serene seated Ganesha with eight arms holding traditional attributes. The trunk curves gracefully left toward the modaka sweet. Carved in white marble with gold detailing on the crown.",
            artistName = "Krishnamurthy S.",
            carvingStyle = "Mysore Style",
            material = "White Marble",
            dimensions = "20\" × 14\" × 10\"",
            price = "₹3,20,000",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9e/Lord_Ganesha%27s_photo.jpg/800px-Lord_Ganesha%27s_photo.jpg",
            isAvailable = false
        ),
        Artwork(
            id = 4,
            title = "Dancing Apsara",
            description = "A celestial dancer captured mid-movement in the Khmer-influenced style of Karnataka temple art. The posture (mudra) follows canonical Natyashastra proportions, with 47 individual bangles carved on each arm.",
            artistName = "Raju Shilpi",
            carvingStyle = "Temple Art Style",
            material = "Sandstone",
            dimensions = "30\" × 12\" × 8\"",
            price = "₹2,75,000",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f1/Apsara.jpg/800px-Apsara.jpg",
            isAvailable = true
        ),
        Artwork(
            id = 5,
            title = "Shiva Linga with Nandi",
            description = "A traditional Shiva Linga with the sacred Nandi bull facing it in devotion. Hand-carved from a single block of black granite sourced from Karimnagar. The peetham (base) is carved with lotus petals.",
            artistName = "Nagaraj Shilpi",
            carvingStyle = "South Indian Temple Style",
            material = "Black Granite",
            dimensions = "16\" × 16\" × 24\"",
            price = "₹4,50,000",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/ae/Shiva_lingam_at_kedareshwara_temple_halebid.jpg/800px-Shiva_lingam_at_kedareshwara_temple_halebid.jpg",
            isAvailable = true
        ),
        Artwork(
            id = 6,
            title = "Buddha in Dhyana Mudra",
            description = "A contemplative Buddha seated in the Dhyana (meditation) mudra. The face has been finished with ultra-fine abrasives to capture a transcendent calm. Inspired by Amaravati school sculptures.",
            artistName = "Venkatesh Rao",
            carvingStyle = "Amaravati Style",
            material = "White Marble",
            dimensions = "22\" × 16\" × 14\"",
            price = "₹5,80,000",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e6/Dhyana_Buddha_Amaravathi.jpg/800px-Dhyana_Buddha_Amaravathi.jpg",
            isAvailable = true
        )
    )

    fun getTimelineSteps(): List<TimelineStep> = listOf(
        TimelineStep(
            stepNumber = 1,
            title = "Stone Selection",
            description = "The master carver visits the quarry and hand-selects the stone. He taps the block with a hammer — the ring of sound reveals internal fractures. Only a stone with a clear, resonant tone is chosen.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a7/Granite_Quarry.jpg/800px-Granite_Quarry.jpg",
            duration = "1 – 2 days"
        ),
        TimelineStep(
            stepNumber = 2,
            title = "Rough Blocking",
            description = "Using a point chisel and hammer, the carver removes large sections of unwanted stone, gradually revealing the rough three-dimensional form. There is no turning back — every strike removes material permanently.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/18/Stonecarving.jpg/800px-Stonecarving.jpg",
            duration = "2 – 3 weeks"
        ),
        TimelineStep(
            stepNumber = 3,
            title = "Shastric Measurement",
            description = "The shilpi applies the rules of Shilpa Shastra — the ancient Hindu treatise on sculpture — measuring the icon's proportions with a silpi-sutram (measuring cord). Every limb, every feature follows canonical ratios.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d0/Hindu_temple_Sculpture.jpg/800px-Hindu_temple_Sculpture.jpg",
            duration = "3 – 5 days"
        ),
        TimelineStep(
            stepNumber = 4,
            title = "Refined Carving",
            description = "Using a tooth chisel, the sculptor shapes finer forms — facial features, the curves of limbs, garment folds. This stage demands a deep understanding of human anatomy and classical iconography.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/98/Stone_carving_detail.jpg/800px-Stone_carving_detail.jpg",
            duration = "4 – 8 weeks"
        ),
        TimelineStep(
            stepNumber = 5,
            title = "Intricate Detailing",
            description = "Tiny riffler files and diamond-tipped tools carve jewelry, inscriptions, and surface ornamentation. A single bangle with its engraved beads may take two full days. This is where the master's skill becomes truly visible.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6f/Carved_stone_detail.jpg/800px-Carved_stone_detail.jpg",
            duration = "3 – 6 weeks"
        ),
        TimelineStep(
            stepNumber = 6,
            title = "Finishing & Polishing",
            description = "The sculpture is polished with progressively finer wet sandpaper, from 80-grit to 3000-grit, then finished with a natural oil to deepen the stone's lustre. The final piece gleams as if lit from within.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/Stone_polish.jpg/800px-Stone_polish.jpg",
            duration = "1 – 2 weeks"
        )
    )

    fun getHeritageStyles(): List<HeritageStyle> = listOf(
        HeritageStyle(
            id = 1,
            name = "Hoysala Style",
            origin = "Hassan & Shivamogga districts, Karnataka",
            period = "11th – 14th Century CE",
            description = "Named after the Hoysala dynasty that ruled Karnataka from the 11th to 14th centuries, this style is instantly recognisable by its star-shaped (stellate) floor plan and densely layered friezes. Every inch of surface is covered with carved figures, elephants, horses, scrolling foliage, and mythological scenes in horizontal bands (bhumika). The soft chloritic schist (soapstone) used by Hoysala artists allows extraordinarily fine detail that hardens after exposure to air.",
            characteristics = listOf(
                "Star-shaped (stellate) base plan",
                "Dense horizontal friezes of figures, animals, and floral motifs",
                "Feminine bracket figures (madanikas) with elaborate jewelry",
                "Material: soft soapstone (chloritic schist)",
                "Intricate openwork and undercutting",
                "Visible at Belur, Halebidu, and Somanathapura temples"
            ),
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2c/Hoysala_architecture_belur.jpg/800px-Hoysala_architecture_belur.jpg"
        ),
        HeritageStyle(
            id = 2,
            name = "Chola Style",
            origin = "Thanjavur & Kumbakonam, Tamil Nadu",
            period = "9th – 13th Century CE",
            description = "The Chola dynasty produced some of the world's finest bronze and stone sculpture. The iconic Chola Nataraja — Shiva as Lord of the Cosmic Dance — remains an unparalleled achievement in world art. Chola sculptors mastered the lost-wax (cire perdue) casting technique for bronzes, and worked in granite for temple icons. The style emphasises graceful movement, serene facial expression, and a perfect balance between ornament and the underlying human form.",
            characteristics = listOf(
                "Graceful, fluid movement in static sculpture",
                "Lost-wax (cire perdue) technique for bronze icons",
                "Serene, idealised facial features",
                "Precise iconographic conventions from Agama texts",
                "Fine jewelry carved with great precision",
                "Master bronze works: Nataraja, Parvati, Ardhanarishvara"
            ),
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/Shiva_as_the_Lord_of_Dance_LACMA_edit.jpg/800px-Shiva_as_the_Lord_of_Dance_LACMA_edit.jpg"
        ),
        HeritageStyle(
            id = 3,
            name = "Mysore Style",
            origin = "Mysore city, Karnataka",
            period = "14th Century CE – Present",
            description = "Developed under the Vijayanagara Empire and refined by the Mysore Wodeyar dynasty, the Mysore style is characterised by vibrant use of gold leaf (gesso work) combined with stone and wood carving. The style reached its apex under Krishna Raja Wadiyar IV in the early 20th century. Mysore woodcarving features intricate lattice screens (jalis), floral motifs, and figural panels in rosewood and sandalwood.",
            characteristics = listOf(
                "Gold leaf (gesso) detailing on carved surfaces",
                "Exquisite rosewood and sandalwood carving",
                "Intricate lattice jali screens",
                "Vibrant colour combined with carving",
                "Palace art tradition under royal patronage",
                "Famous for ivory carving and sandalwood work"
            ),
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/Mysore_Palace_Interior.jpg/800px-Mysore_Palace_Interior.jpg"
        )
    )
}
