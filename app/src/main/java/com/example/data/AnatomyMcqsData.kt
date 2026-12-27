package com.example.data

import com.example.data.model.AnatomyRegion
import com.example.data.model.McqQuestion

object AnatomyMcqsData {
    val allQuestions: List<McqQuestion> = listOf(
        // GENERAL ANATOMY & OSTEOLOGY (6)
        McqQuestion(
            id = "mcq_g1",
            region = AnatomyRegion.GENERAL,
            prompt = "Which vertical plane divides the human body into EQUAL right and left halves?",
            options = listOf("Coronal plane", "Median (Midsagittal) plane", "Transverse plane", "Parasagittal plane"),
            correctIndex = 1,
            explanation = "The median (midsagittal) plane passes strictly through the midline, yielding equal right and left halves.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_g2",
            region = AnatomyRegion.GENERAL,
            prompt = "Which zone of a growing long bone is MOST susceptible to acute haematogenous osteomyelitis?",
            options = listOf("Diaphysis", "Articular cartilage", "Metaphysis", "Periosteum"),
            correctIndex = 2,
            explanation = "Metaphyseal end-arteries form hairpin capillary loops next to the epiphyseal plate, causing sluggish flow that traps circulating bacteria.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_g3",
            region = AnatomyRegion.GENERAL,
            prompt = "The first carpometacarpal joint (base of thumb) is a classic example of which synovial joint type?",
            options = listOf("Hinge joint", "Pivot joint", "Saddle (Sellar) joint", "Plane joint"),
            correctIndex = 2,
            explanation = "Concavo-convex reciprocal surfaces make the 1st CMC joint a classic saddle joint, permitting opposition.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_g4",
            region = AnatomyRegion.GENERAL,
            prompt = "Which bone is classified as a modified long bone lacking a medullary cavity?",
            options = listOf("Humerus", "Clavicle", "Femur", "Tibia"),
            correctIndex = 1,
            explanation = "The clavicle develops mostly in membrane, lies horizontally, is subcutaneous throughout, and lacks a medullary cavity.",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_g5",
            region = AnatomyRegion.GENERAL,
            prompt = "According to Hilton's Law, the nerve supplying a joint also supplies:",
            options = listOf(
                "Only the bone marrow of adjacent bones",
                "The muscles acting on that joint and skin over their insertions",
                "Adjacent lymphatic vessels",
                "Visceral organs in the same cavity"
            ),
            correctIndex = 1,
            explanation = "Hilton's Law explains referred pain, such as hip pathology presenting as knee pain via the obturator nerve.",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_g6",
            region = AnatomyRegion.GENERAL,
            prompt = "What is the structural classification of the median atlanto-axial joint?",
            options = listOf("Ball and socket", "Condylar", "Pivot (Trochoid)", "Ellipsoid"),
            correctIndex = 2,
            explanation = "Rotation of the atlas around the odontoid process (dens) of the axis defines a uniaxial pivot joint.",
            difficulty = "Easy"
        ),

        // UPPER LIMB (6)
        McqQuestion(
            id = "mcq_u1",
            region = AnatomyRegion.UPPER_LIMB,
            prompt = "Erb's palsy results from injury to which part of the brachial plexus?",
            options = listOf("Lower trunk (C8–T1)", "Upper trunk (C5–C6)", "Middle trunk (C7)", "Medial cord"),
            correctIndex = 1,
            explanation = "Traction injury at Erb's point damages C5 and C6 roots (upper trunk), yielding the 'waiter's tip' deformity.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_u2",
            region = AnatomyRegion.UPPER_LIMB,
            prompt = "Which muscle divides the axillary artery into its three anatomical parts?",
            options = listOf("Pectoralis major", "Subscapularis", "Pectoralis minor", "Teres major"),
            correctIndex = 2,
            explanation = "Pectoralis minor crosses anterior to the axillary artery, defining 1st (proximal), 2nd (posterior), and 3rd (distal) parts.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_u3",
            region = AnatomyRegion.UPPER_LIMB,
            prompt = "Fracture of the shaft of the humerus in the spiral (radial) groove classically causes:",
            options = listOf("Claw hand", "Ape thumb deformity", "Wrist drop", "Winging of scapula"),
            correctIndex = 2,
            explanation = "Radial nerve runs directly in the spiral groove; its injury paralyses wrist and finger extensors causing wrist drop.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_u4",
            region = AnatomyRegion.UPPER_LIMB,
            prompt = "Which nerve arises directly from the C5, C6, and C7 roots of the brachial plexus?",
            options = listOf("Axillary nerve", "Long thoracic nerve", "Ulnar nerve", "Radial nerve"),
            correctIndex = 1,
            explanation = "The long thoracic nerve (of Bell) supplies serratus anterior; injury causes winging of the scapula.",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_u5",
            region = AnatomyRegion.UPPER_LIMB,
            prompt = "Which structure is compressed inside the carpal tunnel causing 'ape thumb' deformity?",
            options = listOf("Ulnar nerve", "Median nerve", "Radial artery", "Superficial radial nerve"),
            correctIndex = 1,
            explanation = "Compression of the median nerve beneath the flexor retinaculum weakens thenar muscles and causes lateral 3½-digit numbness.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_u6",
            region = AnatomyRegion.UPPER_LIMB,
            prompt = "The 'regimental badge' area of sensory loss over the lateral shoulder indicates injury to the:",
            options = listOf("Suprascapular nerve", "Axillary nerve", "Musculocutaneous nerve", "Thoracodorsal nerve"),
            correctIndex = 1,
            explanation = "The axillary nerve (C5–C6) supplies the deltoid and gives off the upper lateral cutaneous nerve of the arm.",
            difficulty = "Medium"
        ),

        // LOWER LIMB (6)
        McqQuestion(
            id = "mcq_l1",
            region = AnatomyRegion.LOWER_LIMB,
            prompt = "From LATERAL to MEDIAL, what is the correct order of structures in the femoral triangle?",
            options = listOf(
                "Vein, Artery, Nerve, Lymphatics",
                "Nerve, Artery, Vein, Lymphatics",
                "Artery, Nerve, Vein, Lymphatics",
                "Lymphatics, Vein, Artery, Nerve"
            ),
            correctIndex = 1,
            explanation = "Remember the classic mnemonic NAVL: Nerve (outside sheath), Artery, Vein, Lymphatics (femoral canal).",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_l2",
            region = AnatomyRegion.LOWER_LIMB,
            prompt = "Which muscle initiates 'unlocking' of the fully extended knee joint?",
            options = listOf("Sartorius", "Biceps femoris", "Popliteus", "Gastrocnemius"),
            correctIndex = 2,
            explanation = "Popliteus laterally rotates the femur on the fixed tibia (weight-bearing) to unlock the knee before flexion.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_l3",
            region = AnatomyRegion.LOWER_LIMB,
            prompt = "The great saphenous vein ascends at the ankle directly:",
            options = listOf(
                "Posterior to medial malleolus",
                "Anterior to medial malleolus",
                "Posterior to lateral malleolus",
                "Anterior to lateral malleolus"
            ),
            correctIndex = 1,
            explanation = "The GSV passes ~2.5 cm anterior to the medial malleolus — a reliable anatomical landmark for venous cutdown.",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_l4",
            region = AnatomyRegion.LOWER_LIMB,
            prompt = "In the Unhappy Triad of O'Donoghue, which THREE structures of the knee are torn together?",
            options = listOf(
                "ACL, Medial Meniscus, Medial Collateral Ligament",
                "PCL, Lateral Meniscus, Fibular Collateral Ligament",
                "ACL, PCL, Patellar tendon",
                "MCL, LCL, Medial Meniscus"
            ),
            correctIndex = 0,
            explanation = "Because the medial meniscus attaches firmly to the MCL, a forceful lateral blow injures MCL, medial meniscus, and ACL.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_l5",
            region = AnatomyRegion.LOWER_LIMB,
            prompt = "The sciatic nerve normally exits the pelvis through the greater sciatic foramen:",
            options = listOf("Above piriformis", "Below piriformis", "Through obturator canal", "Behind sartorius"),
            correctIndex = 1,
            explanation = "Piriformis is the key gluteal landmark; the sciatic nerve (L4–S3) emerges inferior to its lower border.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_l6",
            region = AnatomyRegion.LOWER_LIMB,
            prompt = "Injury to the common peroneal nerve wrapping around the neck of the fibula results in:",
            options = listOf("Loss of knee extension", "Clawing of toes", "Foot drop", "Trendelenburg gait"),
            correctIndex = 2,
            explanation = "Paralysis of the anterior leg dorsiflexors causes foot drop and a characteristic high-stepping gait.",
            difficulty = "Medium"
        ),

        // THORAX (6)
        McqQuestion(
            id = "mcq_t1",
            region = AnatomyRegion.THORAX,
            prompt = "At which vertebral level does the OESOPHAGEAL opening pierce the diaphragm?",
            options = listOf("T6", "T8", "T10", "T12"),
            correctIndex = 2,
            explanation = "'I Ate Ten Eggs At Twelve': Caval opening = T8, Oesophageal opening = T10, Aortic hiatus = T12.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_t2",
            region = AnatomyRegion.THORAX,
            prompt = "The apex beat of the normal adult heart is formed exclusively by the:",
            options = listOf("Right atrium", "Right ventricle", "Left atrium", "Left ventricle"),
            correctIndex = 3,
            explanation = "The apex sits in the left 5th intercostal space medial to the midclavicular line and is formed by the thick left ventricle.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_t3",
            region = AnatomyRegion.THORAX,
            prompt = "Which structure is located in the intercostal groove from SUPERIOR to INFERIOR?",
            options = listOf("Nerve, Artery, Vein", "Vein, Artery, Nerve", "Artery, Vein, Nerve", "Vein, Nerve, Artery"),
            correctIndex = 1,
            explanation = "VAN (Vein, Artery, Nerve) lies sheltered inside the subcostal groove — hence needles are inserted above the lower rib.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_t4",
            region = AnatomyRegion.THORAX,
            prompt = "In which chamber of the heart is the moderator band (septomarginal trabecula) found?",
            options = listOf("Right atrium", "Right ventricle", "Left atrium", "Left ventricle"),
            correctIndex = 1,
            explanation = "The moderator band bridges the septum to the anterior papillary muscle in the right ventricle and transmits the right bundle branch.",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_t5",
            region = AnatomyRegion.THORAX,
            prompt = "What is the sole MOTOR nerve supply of the thoracoabdominal diaphragm?",
            options = listOf("Vagus nerve (CN X)", "Lower 6 intercostal nerves", "Phrenic nerve (C3, C4, C5)", "Thoracodorsal nerve"),
            correctIndex = 2,
            explanation = "'C3, 4, 5 keeps the diaphragm alive!' Peripheral sensation comes from lower 6 intercostal nerves.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_t6",
            region = AnatomyRegion.THORAX,
            prompt = "Aspirated foreign bodies most frequently lodge in the RIGHT principal bronchus because it is:",
            options = listOf(
                "Narrower and longer",
                "Wider, shorter, and more vertical",
                "More horizontal and coiled",
                "Directly attached to the aorta"
            ),
            correctIndex = 1,
            explanation = "At ~2.5 cm long, wider calibre, and steep angle, the right bronchus is nearly continuous with the trachea.",
            difficulty = "Easy"
        ),

        // ABDOMEN & PELVIS (6)
        McqQuestion(
            id = "mcq_a1",
            region = AnatomyRegion.ABDOMEN,
            prompt = "The portal vein is formed behind the neck of the pancreas by the union of:",
            options = listOf(
                "Splenic vein + Inferior mesenteric vein",
                "Splenic vein + Superior mesenteric vein",
                "Hepatic vein + IVC",
                "Left gastric vein + Right gastric vein"
            ),
            correctIndex = 1,
            explanation = "Union of the splenic vein and superior mesenteric vein (SMV) at L1–L2 creates the hepatic portal vein.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_a2",
            region = AnatomyRegion.ABDOMEN,
            prompt = "Which anatomical structure separates a DIRECT from an INDIRECT inguinal hernia?",
            options = listOf(
                "Femoral vein",
                "Inferior epigastric artery",
                "Lacunar ligament",
                "Round ligament"
            ),
            correctIndex = 1,
            explanation = "Indirect hernias emerge LATERAL to the inferior epigastric artery; direct hernias bulge MEDIAL to it through Hesselbach's triangle.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_a3",
            region = AnatomyRegion.ABDOMEN,
            prompt = "From ANTERIOR to POSTERIOR, structures at the hilum of the kidney are arranged as:",
            options = listOf("Artery, Vein, Pelvis", "Pelvis, Artery, Vein", "Vein, Artery, Pelvis", "Vein, Pelvis, Artery"),
            correctIndex = 2,
            explanation = "Mnemonic V-A-P (Vein, Artery, Pelvis) from front to back at the renal hilum.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_a4",
            region = AnatomyRegion.ABDOMEN,
            prompt = "Why is the RIGHT kidney situated slightly lower than the left kidney?",
            options = listOf(
                "Position of the spleen",
                "Presence of the large right lobe of liver",
                "Weight of the descending colon",
                "Shape of the psoas muscle"
            ),
            correctIndex = 1,
            explanation = "The bulky right hepatic lobe pushes the right kidney approximately 1–2 cm inferiorly compared to the left.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_a5",
            region = AnatomyRegion.ABDOMEN,
            prompt = "Which of the following is NOT part of the portal triad in the hepatoduodenal ligament?",
            options = listOf("Portal vein", "Proper hepatic artery", "Common bile duct", "Hepatic vein"),
            correctIndex = 3,
            explanation = "Hepatic veins drain posteriorly directly into the IVC; the portal triad contains portal vein, hepatic artery, and bile duct.",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_a6",
            region = AnatomyRegion.ABDOMEN,
            prompt = "The deep inguinal ring is an opening located in the:",
            options = listOf(
                "External oblique aponeurosis",
                "Internal oblique muscle",
                "Fascia transversalis",
                "Peritoneum"
            ),
            correctIndex = 2,
            explanation = "The deep ring lies in the fascia transversalis ~1.25 cm above the mid-inguinal point.",
            difficulty = "Medium"
        ),

        // HEAD, NECK & NEUROANATOMY (6)
        McqQuestion(
            id = "mcq_h1",
            region = AnatomyRegion.HEAD_NECK,
            prompt = "Which layer of the scalp is known as the 'dangerous area' of infection spread?",
            options = listOf("Skin", "Dense connective tissue", "Galea aponeurotica", "Loose areolar tissue"),
            correctIndex = 3,
            explanation = "Emissary veins traversing the loose areolar layer can transmit infections directly into intracranial dural venous sinuses.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_h2",
            region = AnatomyRegion.HEAD_NECK,
            prompt = "Which artery does NOT directly participate in forming the Circle of Willis?",
            options = listOf(
                "Anterior cerebral artery",
                "Middle cerebral artery",
                "Posterior cerebral artery",
                "Anterior communicating artery"
            ),
            correctIndex = 1,
            explanation = "The MCA is the direct lateral continuation of the internal carotid artery and does not form part of the arterial polygon.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_h3",
            region = AnatomyRegion.HEAD_NECK,
            prompt = "The facial nerve (CN VII) exits the base of the skull through the:",
            options = listOf("Foramen ovale", "Foramen rotundum", "Stylomastoid foramen", "Jugular foramen"),
            correctIndex = 2,
            explanation = "After traversing the facial canal, CN VII exits at the stylomastoid foramen to enter the parotid gland.",
            difficulty = "Easy"
        ),
        McqQuestion(
            id = "mcq_h4",
            region = AnatomyRegion.HEAD_NECK,
            prompt = "Compression of the optic chiasma by a pituitary adenoma classically produces:",
            options = listOf(
                "Complete right-eye blindness",
                "Bitemporal hemianopia",
                "Bell's palsy",
                "Anosmia"
            ),
            correctIndex = 1,
            explanation = "Decussating nasal retinal fibres (carrying temporal visual fields) lie centrally inside the optic chiasma.",
            difficulty = "High-Yield"
        ),
        McqQuestion(
            id = "mcq_h5",
            region = AnatomyRegion.HEAD_NECK,
            prompt = "Which nerve lies in close relationship to the INFERIOR thyroid artery near the thyroid gland?",
            options = listOf(
                "Hypoglossal nerve",
                "Recurrent laryngeal nerve",
                "Phrenic nerve",
                "Accessory nerve"
            ),
            correctIndex = 1,
            explanation = "Injury to the recurrent laryngeal nerve during inferior thyroid artery ligation causes hoarseness (vocal cord palsy).",
            difficulty = "Medium"
        ),
        McqQuestion(
            id = "mcq_h6",
            region = AnatomyRegion.HEAD_NECK,
            prompt = "Which cranial nerve is the ONLY motor supply to the superior oblique muscle of the eyeball?",
            options = listOf("Oculomotor (CN III)", "Trochlear (CN IV)", "Abducent (CN VI)", "Optic (CN II)"),
            correctIndex = 1,
            explanation = "Remember the classic formula LR6 SO4 R3: Superior Oblique is supplied by the Trochlear nerve (CN IV).",
            difficulty = "Easy"
        )
    )
}
