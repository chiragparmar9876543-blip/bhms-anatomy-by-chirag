package com.example.data

import com.example.R
import com.example.data.model.AnatomyDiagram
import com.example.data.model.AnatomyRegion
import com.example.data.model.DiagramHotspot
import com.example.data.model.SchematicType

object AnatomyDiagramsData {
    val allDiagrams: List<AnatomyDiagram> = listOf(
        AnatomyDiagram(
            id = "diag_heart_plate",
            region = AnatomyRegion.THORAX,
            title = "Heart: Anterior Cutaway Plate",
            plateNumber = "PLATE I",
            subtitle = "Chambers, valves, great vessels & septum",
            imageRes = R.drawable.img_heart_atlas_1798399085249,
            legendNote = "Tap any numbered pin to inspect anatomical details and BHMS viva pearls. Pinch or double-tap to zoom.",
            linkedNoteId = "th_heart",
            hotspots = listOf(
                DiagramHotspot(
                    number = 1,
                    label = "Superior Vena Cava",
                    xFraction = 0.37f,
                    yFraction = 0.27f,
                    category = "Great Vein",
                    description = "Drains deoxygenated blood from the upper half of the body directly into the upper part of the right atrium.",
                    examTip = "SA node sits at the junction of the SVC and right atrium (sulcus terminalis)."
                ),
                DiagramHotspot(
                    number = 2,
                    label = "Arch of Aorta",
                    xFraction = 0.50f,
                    yFraction = 0.22f,
                    category = "Great Artery",
                    description = "Gives off three classic branches: Brachiocephalic trunk, Left common carotid artery, and Left subclavian artery.",
                    examTip = "Begins and ends at the sternal angle (T4/T5 disc level)."
                ),
                DiagramHotspot(
                    number = 3,
                    label = "Pulmonary Trunk",
                    xFraction = 0.52f,
                    yFraction = 0.34f,
                    category = "Great Artery",
                    description = "Emerges from the infundibulum of the right ventricle carrying deoxygenated blood to both lungs.",
                    examTip = "Guarded by the pulmonary semilunar valve (3 cusps)."
                ),
                DiagramHotspot(
                    number = 4,
                    label = "Right Atrium",
                    xFraction = 0.38f,
                    yFraction = 0.49f,
                    category = "Chamber",
                    description = "Receives SVC, IVC, and coronary sinus. Divided internally by crista terminalis into smooth & rough parts.",
                    examTip = "Contains fossa ovalis — remnant of embryonic foramen ovale."
                ),
                DiagramHotspot(
                    number = 5,
                    label = "Tricuspid Valve",
                    xFraction = 0.42f,
                    yFraction = 0.61f,
                    category = "AV Valve",
                    description = "Right atrioventricular valve possessing three cusps anchored to papillary muscles by chordae tendineae.",
                    examTip = "Remember 'Try Before You Buy': Tricuspid (R) vs Bicuspid/Mitral (L)."
                ),
                DiagramHotspot(
                    number = 6,
                    label = "Right Ventricle",
                    xFraction = 0.47f,
                    yFraction = 0.72f,
                    category = "Chamber",
                    description = "Forms the majority of the anterior (sternocostal) surface of the heart; pumps blood through pulmonary circulation.",
                    examTip = "Contains the moderator band carrying the right bundle branch."
                ),
                DiagramHotspot(
                    number = 7,
                    label = "Left Atrium",
                    xFraction = 0.62f,
                    yFraction = 0.47f,
                    category = "Chamber",
                    description = "Forms most of the posterior base of the heart; receives oxygenated blood via four pulmonary veins.",
                    examTip = "Closest chamber to the oesophagus (visible in left atrial enlargement)."
                ),
                DiagramHotspot(
                    number = 8,
                    label = "Mitral (Bicuspid) Valve",
                    xFraction = 0.60f,
                    yFraction = 0.56f,
                    category = "AV Valve",
                    description = "Two-cusped left AV valve preventing backflow into the left atrium during ventricular systole.",
                    examTip = "Best auscultated at the apex beat (left 5th ICS, midclavicular line)."
                ),
                DiagramHotspot(
                    number = 9,
                    label = "Left Ventricle",
                    xFraction = 0.64f,
                    yFraction = 0.69f,
                    category = "Chamber",
                    description = "Thickest cardiac chamber (~3× thicker than right ventricle) generating systemic blood pressure; forms the cardiac apex.",
                    examTip = "Supplied mainly by the LAD branch of the left coronary artery."
                ),
                DiagramHotspot(
                    number = 10,
                    label = "Interventricular Septum",
                    xFraction = 0.55f,
                    yFraction = 0.71f,
                    category = "Septum",
                    description = "Thick muscular wall with a small upper membranous part dividing right and left ventricles.",
                    examTip = "Membranous part is the most common site for Ventricular Septal Defect (VSD)."
                )
            )
        ),
        AnatomyDiagram(
            id = "diag_brain_plate",
            region = AnatomyRegion.HEAD_NECK,
            title = "Brain: Midsagittal Section",
            plateNumber = "PLATE II",
            subtitle = "Cerebrum, corpus callosum, brainstem & cerebellum",
            imageRes = R.drawable.img_brain_sagittal_1798399087293,
            legendNote = "Classic sagittal atlas view highlighting commissural tracts, diencephalon, brainstem, and arbor vitae.",
            linkedNoteId = "hn_brain_stem",
            hotspots = listOf(
                DiagramHotspot(
                    number = 1,
                    label = "Cerebral Cortex",
                    xFraction = 0.47f,
                    yFraction = 0.22f,
                    category = "Telencephalon",
                    description = "Medial surface of frontal and parietal lobes displaying gyri and sulci (e.g., cingulate gyrus above corpus callosum).",
                    examTip = "Medial hemisphere surface is supplied mainly by the Anterior Cerebral Artery."
                ),
                DiagramHotspot(
                    number = 2,
                    label = "Corpus Callosum",
                    xFraction = 0.46f,
                    yFraction = 0.38f,
                    category = "Commissural Fibres",
                    description = "Largest white-matter bridge connecting corresponding areas of right and left cerebral hemispheres.",
                    examTip = "Four parts (anterior→posterior): Rostrum, Genu, Body, Splenium."
                ),
                DiagramHotspot(
                    number = 3,
                    label = "Thalamus",
                    xFraction = 0.47f,
                    yFraction = 0.47f,
                    category = "Diencephalon",
                    description = "Large ovoid grey-matter mass acting as the chief sensory relay station to the cerebral cortex.",
                    examTip = "Olfaction is the only sense that bypasses the thalamus initially."
                ),
                DiagramHotspot(
                    number = 4,
                    label = "Pituitary Gland",
                    xFraction = 0.40f,
                    yFraction = 0.61f,
                    category = "Endocrine",
                    description = "Master endocrine gland suspended from the hypothalamus via the infundibulum inside the sella turcica.",
                    examTip = "Directly beneath the optic chiasma — adenomas cause bitemporal hemianopia."
                ),
                DiagramHotspot(
                    number = 5,
                    label = "Midbrain",
                    xFraction = 0.49f,
                    yFraction = 0.56f,
                    category = "Brainstem",
                    description = "Uppermost brainstem segment housing cerebral aqueduct and nuclei of CN III (oculomotor) & CN IV (trochlear).",
                    examTip = "Tectum contains superior (visual) and inferior (auditory) colliculi."
                ),
                DiagramHotspot(
                    number = 6,
                    label = "Pons",
                    xFraction = 0.50f,
                    yFraction = 0.68f,
                    category = "Brainstem",
                    description = "Bulging bridge connecting midbrain, medulla, and cerebellum; contains nuclei of CN V, VI, VII, VIII.",
                    examTip = "Basilar artery runs vertically in the midline groove on the anterior pons."
                ),
                DiagramHotspot(
                    number = 7,
                    label = "Medulla Oblongata",
                    xFraction = 0.57f,
                    yFraction = 0.80f,
                    category = "Brainstem",
                    description = "Lowest brainstem segment housing vital cardiac, respiratory, and vasomotor centres plus CN IX–XII.",
                    examTip = "Pyramidal decussation occurs here (contralateral motor control)."
                ),
                DiagramHotspot(
                    number = 8,
                    label = "Cerebellum (Arbor Vitae)",
                    xFraction = 0.69f,
                    yFraction = 0.65f,
                    category = "Hindbrain",
                    description = "Tree-like white matter core ('tree of life') controlling balance, muscle tone, posture, and motor coordination.",
                    examTip = "Ipsilateral lesion produces ipsilateral ataxia & intention tremor."
                ),
                DiagramHotspot(
                    number = 9,
                    label = "Occipital Lobe",
                    xFraction = 0.79f,
                    yFraction = 0.46f,
                    category = "Cortex",
                    description = "Contains the calcarine sulcus housing the primary visual cortex (Brodmann area 17).",
                    examTip = "Supplied mainly by the Posterior Cerebral Artery (PCA)."
                )
            )
        ),
        AnatomyDiagram(
            id = "diag_brachial_plexus_plate",
            region = AnatomyRegion.UPPER_LIMB,
            title = "Brachial Plexus & Shoulder Plate",
            plateNumber = "PLATE III",
            subtitle = "Roots, trunks, cords, clavicle & axillary artery relation",
            imageRes = R.drawable.img_brachial_plexus,
            legendNote = "Notice how the plexus emerges from the lower neck, passes beneath the clavicle, and hugs the axillary artery.",
            linkedNoteId = "ul_brachial_plexus",
            hotspots = listOf(
                DiagramHotspot(
                    number = 1,
                    label = "Roots (C5–T1)",
                    xFraction = 0.74f,
                    yFraction = 0.16f,
                    category = "Nerve Roots",
                    description = "Anterior primary rami of spinal nerves C5, C6, C7, C8, and T1 exiting between scalenus anterior & medius.",
                    examTip = "Long thoracic nerve (C5,6,7) arises directly from the roots."
                ),
                DiagramHotspot(
                    number = 2,
                    label = "Trunks (Upper/Mid/Lower)",
                    xFraction = 0.63f,
                    yFraction = 0.23f,
                    category = "Trunks",
                    description = "Upper (C5+C6), Middle (C7), and Lower (C8+T1) trunks cross the posterior triangle of the neck.",
                    examTip = "Upper trunk damage = Erb's palsy; Lower trunk damage = Klumpke's palsy."
                ),
                DiagramHotspot(
                    number = 3,
                    label = "Clavicle (Divisions Beneath)",
                    xFraction = 0.52f,
                    yFraction = 0.26f,
                    category = "Landmark",
                    description = "Beneath the middle third of the clavicle, each trunk splits into anterior and posterior divisions.",
                    examTip = "Clavicle fractures are the commonest bone injury putting cords at risk."
                ),
                DiagramHotspot(
                    number = 4,
                    label = "Cords (Lat, Med, Post)",
                    xFraction = 0.47f,
                    yFraction = 0.36f,
                    category = "Cords",
                    description = "Three cords named strictly by their relation to the 2nd part of the axillary artery.",
                    examTip = "All 3 posterior divisions unite to form the Posterior Cord."
                ),
                DiagramHotspot(
                    number = 5,
                    label = "Axillary Artery",
                    xFraction = 0.39f,
                    yFraction = 0.43f,
                    category = "Artery",
                    description = "Direct continuation of subclavian artery at outer border of 1st rib; becomes brachial artery at teres major.",
                    examTip = "Pectoralis minor divides it into 1st, 2nd, and 3rd parts."
                ),
                DiagramHotspot(
                    number = 6,
                    label = "Terminal Branches",
                    xFraction = 0.27f,
                    yFraction = 0.62f,
                    category = "Nerves",
                    description = "Musculocutaneous, Median, Ulnar, Radial, and Axillary nerves supply motor & sensory innervation to the upper limb.",
                    examTip = "Remember the classic 'M' shape formed anterior to the 3rd part of axillary artery."
                ),
                DiagramHotspot(
                    number = 7,
                    label = "Head of Humerus",
                    xFraction = 0.28f,
                    yFraction = 0.41f,
                    category = "Bone",
                    description = "Articulates with glenoid cavity of scapula. Axillary nerve wraps around the surgical neck immediately inferior to it.",
                    examTip = "Inferior shoulder dislocation endangers the axillary nerve."
                ),
                DiagramHotspot(
                    number = 8,
                    label = "Manubrium of Sternum",
                    xFraction = 0.82f,
                    yFraction = 0.40f,
                    category = "Bone",
                    description = "Uppermost segment of the sternum articulating with clavicles and 1st pair of costal cartilages.",
                    examTip = "Sternal angle (Louis) marks T4/T5 disc & 2nd rib articulation."
                )
            )
        ),
        AnatomyDiagram(
            id = "diag_femoral_plate",
            region = AnatomyRegion.LOWER_LIMB,
            title = "Femoral Triangle Plate",
            plateNumber = "PLATE IV",
            subtitle = "Right anterior thigh showing NAV relation & boundaries",
            imageRes = R.drawable.img_femoral_triangle_1798399085450,
            legendNote = "Classic lateral-to-medial order: Nerve (amber), Artery (crimson), Vein (teal), then Lymphatics/Canal.",
            linkedNoteId = "ll_femoral_triangle",
            hotspots = listOf(
                DiagramHotspot(
                    number = 1,
                    label = "Inguinal Ligament (Base)",
                    xFraction = 0.52f,
                    yFraction = 0.27f,
                    category = "Boundary",
                    description = "Folded lower border of external oblique aponeurosis spanning from ASIS (lateral) to pubic tubercle (medial).",
                    examTip = "Mid-inguinal point marks the surface landmark of the femoral pulse."
                ),
                DiagramHotspot(
                    number = 2,
                    label = "Femoral Nerve (Lateral)",
                    xFraction = 0.47f,
                    yFraction = 0.39f,
                    category = "Nerve",
                    description = "Largest branch of lumbar plexus (L2–L4). Lies OUTSIDE the femoral sheath, lateral to the femoral artery.",
                    examTip = "Supplies anterior thigh compartment (quadriceps femoris)."
                ),
                DiagramHotspot(
                    number = 3,
                    label = "Femoral Artery (Middle)",
                    xFraction = 0.52f,
                    yFraction = 0.43f,
                    category = "Artery",
                    description = "Chief arterial supply of lower limb; continuation of external iliac artery inside the lateral compartment of femoral sheath.",
                    examTip = "Common site for arterial blood gas sampling and angiography."
                ),
                DiagramHotspot(
                    number = 4,
                    label = "Femoral Vein (Medial)",
                    xFraction = 0.56f,
                    yFraction = 0.46f,
                    category = "Vein",
                    description = "Occupies intermediate compartment of femoral sheath, medial to the artery; receives the great saphenous vein.",
                    examTip = "Central venous access target found immediately medial to femoral pulse."
                ),
                DiagramHotspot(
                    number = 5,
                    label = "Sartorius (Lateral Wall)",
                    xFraction = 0.46f,
                    yFraction = 0.55f,
                    category = "Muscle",
                    description = "Longest muscle in the body ('tailor's muscle'); its medial border forms the lateral boundary of the femoral triangle.",
                    examTip = "Mnemonic: F-A-B (Flexion, Abduction, Lateral rotation of hip + flexion of knee)."
                ),
                DiagramHotspot(
                    number = 6,
                    label = "Adductor Longus (Medial Wall)",
                    xFraction = 0.60f,
                    yFraction = 0.53f,
                    category = "Muscle",
                    description = "Triangular adductor muscle whose medial border defines the medial limit of the triangle.",
                    examTip = "Forms part of the floor as well as the medial wall (note exam variations)."
                ),
                DiagramHotspot(
                    number = 7,
                    label = "Apex of Triangle",
                    xFraction = 0.54f,
                    yFraction = 0.69f,
                    category = "Landmark",
                    description = "Point where medial borders of sartorius and adductor longus meet; continues downward into the Adductor (Hunter's) canal.",
                    examTip = "Femoral artery exits the adductor hiatus to become the popliteal artery."
                )
            )
        ),
        AnatomyDiagram(
            id = "diag_brachial_flow",
            region = AnatomyRegion.UPPER_LIMB,
            title = "Brachial Plexus Schematic",
            plateNumber = "SCHEMA V",
            subtitle = "Flowchart: Roots → Trunks → Divisions → Cords → Branches",
            schematicType = SchematicType.BRACHIAL_PLEXUS_FLOW,
            legendNote = "Essential line diagram students must reproduce in 1st Year BHMS Paper I long-answer exams.",
            linkedNoteId = "ul_brachial_plexus"
        ),
        AnatomyDiagram(
            id = "diag_abdomen_regions",
            region = AnatomyRegion.ABDOMEN,
            title = "Nine Regions of Abdomen",
            plateNumber = "SCHEMA VI",
            subtitle = "Subcostal, transtubercular & midclavicular planes",
            schematicType = SchematicType.ABDOMEN_NINE_REGIONS,
            legendNote = "Top horizontal line: Subcostal/Transpyloric plane (L1–L3). Bottom line: Transtubercular plane (L5).",
            linkedNoteId = "ab_inguinal_canal"
        ),
        AnatomyDiagram(
            id = "diag_long_bone",
            region = AnatomyRegion.GENERAL,
            title = "Parts & Blood Supply of Long Bone",
            plateNumber = "SCHEMA VII",
            subtitle = "Epiphysis, epiphyseal plate, metaphysis & diaphysis",
            schematicType = SchematicType.LONG_BONE_STRUCTURE,
            legendNote = "Classic Paper I osteology sketch highlighting the four sets of arteries supplying a typical growing long bone.",
            linkedNoteId = "gen_long_bone"
        ),
        AnatomyDiagram(
            id = "diag_diaphragm_schema",
            region = AnatomyRegion.THORAX,
            title = "Diaphragm Openings (T8, T10, T12)",
            plateNumber = "SCHEMA VIII",
            subtitle = "Inferior view showing major hiatuses & transmitted structures",
            schematicType = SchematicType.DIAPHRAGM_OPENINGS,
            legendNote = "High-yield viva diagram: remember caval opening is in the central tendon, oesophageal in right crus, aortic behind median arcuate ligament.",
            linkedNoteId = "th_diaphragm"
        )
    )
}
