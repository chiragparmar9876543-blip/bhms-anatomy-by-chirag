package com.example.data

import com.example.data.model.AnatomyNote
import com.example.data.model.AnatomyRegion
import com.example.data.model.ExamTag

object AnatomyNotesData {
    val allNotes: List<AnatomyNote> = listOf(
        // 1. GENERAL ANATOMY & OSTEOLOGY
        AnatomyNote(
            id = "gen_planes",
            region = AnatomyRegion.GENERAL,
            title = "Anatomical Position & Planes",
            summary = "Fundamental spatial reference used across dissection halls, clinical reporting, and osteology vivas.",
            examTag = ExamTag.VIVA,
            keyPoints = listOf(
                "Body stands erect, eyes looking straight forward (Frankfurt plane horizontal), arms by the sides with palms facing anteriorly, thumbs pointing laterally, feet slightly apart with toes forward.",
                "Median (Midsagittal) Plane: vertical plane dividing the body into equal right and left halves.",
                "Sagittal (Parasagittal) Plane: vertical plane parallel to the median plane dividing into unequal right and left parts.",
                "Coronal (Frontal) Plane: vertical plane perpendicular to median plane dividing into anterior (ventral) and posterior (dorsal) parts.",
                "Transverse (Horizontal / Axial) Plane: divides the body into superior (cranial) and inferior (caudal) parts.",
                "Special directional terms: Ipsilateral (same side), Contralateral (opposite side), Proximal (near trunk), Distal (away from trunk), Superficial vs. Deep."
            ),
            clinicalPearl = "In radiology, axial CT slices are always viewed as if looking upward from the patient's feet (patient's right side appears on the viewer's left).",
            mnemonicTitle = "Supine vs Prone",
            mnemonicText = "Supine = lying on your SPINE (face up). Prone = lying face down (for back/gluteal dissection).",
            vivaQuestions = listOf(
                "Why is the supine position used to describe the brain and forearm differently?",
                "Define Frankfurt horizontal plane."
            )
        ),
        AnatomyNote(
            id = "gen_long_bone",
            region = AnatomyRegion.GENERAL,
            title = "Classification & Parts of a Long Bone",
            summary = "Macroscopic anatomy, blood supply, and ossification essentials of typical long bones (humerus, femur, tibia).",
            examTag = ExamTag.LONG_Q,
            keyPoints = listOf(
                "Epiphysis: rounded articular ends formed from secondary ossification centres; covered by hyaline articular cartilage (no periosteum).",
                "Diaphysis: tubular shaft made of compact bone enclosing the medullary cavity containing yellow bone marrow.",
                "Metaphysis: flared, highly vascular growing zone adjacent to the epiphyseal plate; hairpin loops of end-arteries slow blood flow here.",
                "Epiphyseal Plate (Physis): hyaline cartilage disc responsible for longitudinal growth until skeletal fusion.",
                "Periosteum: outer fibrous + inner osteogenic (cambium) layer; supplies outer 1/3 of cortex and is richly innervated by pain fibres.",
                "Blood supply (4 sets): Nutrient artery (inner 2/3 cortex & marrow), Periosteal arteries (outer 1/3 cortex), Metaphyseal arteries, Epiphyseal arteries."
            ),
            clinicalPearl = "Acute haematogenous osteomyelitis in children preferentially localises in the metaphysis because hairpin loops of metaphyseal capillaries cause sluggish flow and trap bacteria.",
            mnemonicTitle = "Growing End of Long Bone",
            mnemonicText = "Upper Limb: 'To the elbow I go, from the knee I flee' — growing ends are shoulder & wrist (away from elbow), and around the knee (lower femur, upper tibia).",
            linkedDiagramId = "diag_long_bone",
            vivaQuestions = listOf(
                "Why is the nutrient foramen directed away from the growing end?",
                "Give examples of a modified long bone (Clavicle) and pneumatic bones (Maxilla, Sphenoid)."
            )
        ),
        AnatomyNote(
            id = "gen_joints",
            region = AnatomyRegion.GENERAL,
            title = "Synovial Joints Classification",
            summary = "Structural and functional classification of freely movable joints with high-yield anatomical examples.",
            examTag = ExamTag.HIGH_YIELD,
            keyPoints = listOf(
                "Plane (Gliding): flat articular surfaces allowing sliding — Intercarpal, intertarsal, acromioclavicular joints.",
                "Hinge (Ginglymus): uniaxial flexion-extension — Elbow, ankle, interphalangeal joints.",
                "Pivot (Trochoid): uniaxial rotation around central axis — Superior radioulnar, median atlanto-axial joint.",
                "Condylar (Bicondylar): two distinct condyles — Knee joint, temporomandibular joint (TMJ).",
                "Ellipsoid: oval convex into concave socket (biaxial, no rotation) — Wrist (radiocarpal), metacarpophalangeal joints.",
                "Saddle (Sellar): concavo-convex reciprocal surfaces — 1st carpometacarpal joint (thumb), sternoclavicular joint.",
                "Ball & Socket (Spheroidal): multiaxial mobility — Shoulder (glenohumeral) and hip joints."
            ),
            clinicalPearl = "Hilton's Law: The nerve supplying a joint also supplies the muscles moving that joint and the skin overlying its distal insertions (explains referred knee pain in hip pathology via the obturator nerve).",
            mnemonicTitle = "Synovial Joint Types",
            mnemonicText = "Please Help People Choose Every Smart Bone — Plane, Hinge, Pivot, Condylar, Ellipsoid, Saddle, Ball & Socket.",
            vivaQuestions = listOf(
                "State Hilton's Law with one clinical example.",
                "Why is the shoulder joint more prone to dislocation than the hip joint?"
            )
        ),

        // 2. UPPER LIMB
        AnatomyNote(
            id = "ul_brachial_plexus",
            region = AnatomyRegion.UPPER_LIMB,
            title = "Brachial Plexus (C5–T1)",
            summary = "Formation, divisions, cords, major branches, and classic nerve-root injury syndromes (Erb's & Klumpke's palsy).",
            examTag = ExamTag.LONG_Q,
            keyPoints = listOf(
                "Roots (5): Anterior primary rami of C5, C6, C7, C8, T1 emerging between scalenus anterior and scalenus medius.",
                "Trunks (3): Upper (C5+C6), Middle (C7), Lower (C8+T1) lying in the posterior triangle of the neck.",
                "Divisions (6): Each trunk splits behind the clavicle into Anterior (flexors) and Posterior (extensors) divisions.",
                "Cords (3) named by relation to the 2nd part of axillary artery: Lateral (Ant U+M), Medial (Ant L), Posterior (all 3 Post divisions).",
                "Key Branches: Lateral cord → Musculocutaneous & lateral root of median; Medial cord → Ulnar & medial root of median; Posterior cord → Axillary & Radial.",
                "Branches from Roots: Long thoracic nerve (C5,6,7 → Serratus anterior) & Dorsal scapular nerve (C5 → Rhomboids)."
            ),
            clinicalPearl = "Erb's Palsy (Upper trunk C5–C6, Erb's point): 'Policeman's tip / Waiter's tip' deformity (arm adducted, medially rotated, elbow extended, forearm pronated). Klumpke's Palsy (Lower trunk C8–T1): Complete claw hand + Horner's syndrome (ptosis, miosis, anhidrosis).",
            mnemonicTitle = "Plexus Order & Cord Branches",
            mnemonicText = "Remember To Drink Cold Beer = Roots, Trunks, Divisions, Cords, Branches.\nPosterior cord: ULTRA (Upper subscapular, Lower subscapular, Thoracodorsal, Radial, Axillary).",
            linkedDiagramId = "diag_brachial_plexus_plate",
            vivaQuestions = listOf(
                "Which 6 nerves meet at Erb's point?",
                "What deformity results from injury to the long thoracic nerve?"
            )
        ),
        AnatomyNote(
            id = "ul_axilla",
            region = AnatomyRegion.UPPER_LIMB,
            title = "Axilla: Boundaries & Contents",
            summary = "Pyramidal space between upper thoracic wall and arm transmitting neurovascular structures to the upper limb.",
            examTag = ExamTag.HIGH_YIELD,
            keyPoints = listOf(
                "Apex (Cervico-axillary canal): Bounded by clavicle (anterior), 1st rib (medial), superior border of scapula (posterior).",
                "Anterior Wall: Pectoralis major, pectoralis minor, subclavius, and clavipectoral fascia.",
                "Posterior Wall: Subscapularis (above), teres major & latissimus dorsi (below).",
                "Medial Wall: Upper 4–5 ribs with intercostal spaces and upper part of serratus anterior.",
                "Lateral Wall: Narrow intertubercular sulcus of humerus with coracobrachialis & short head of biceps.",
                "Major Contents: Axillary artery (3 parts divided by pectoralis minor), axillary vein, cords & branches of brachial plexus, 5 groups of axillary lymph nodes, axillary tail of Spence (breast)."
            ),
            clinicalPearl = "The central and apical groups of axillary lymph nodes drain ~75% of breast lymph; axillary clearance risks injury to the long thoracic nerve (winging of scapula) and thoracodorsal nerve.",
            mnemonicTitle = "5 Axillary Lymph Node Groups",
            mnemonicText = "A-P-L-C-A: Anterior (pectoral), Posterior (subscapular), Lateral (humeral), Central, Apical.",
            vivaQuestions = listOf(
                "Name the muscle that divides the axillary artery into 3 parts.",
                "What is the axillary tail of Spence?"
            )
        ),
        AnatomyNote(
            id = "ul_nerve_lesions",
            region = AnatomyRegion.UPPER_LIMB,
            title = "Upper Limb Nerve Lesions & Hand Deformities",
            summary = "Rapid comparison of radial, median, and ulnar nerve injuries frequently asked in BHMS theory & vivas.",
            examTag = ExamTag.VIVA,
            keyPoints = listOf(
                "Radial Nerve (C5–T1) — spiral groove injury: Wrist drop (loss of wrist & MCP extensors) + sensory loss on anatomical snuffbox.",
                "Median Nerve (C5–T1) — 'Labourer's Nerve': Carpal tunnel syndrome (wrist) produces 'Ape thumb deformity' (loss of opposition) & sensory loss over lateral 3½ digits.",
                "High Median Nerve injury (supracondylar fracture): 'Pointing index / Benediction hand' on attempting to make a fist.",
                "Ulnar Nerve (C8–T1) — 'Musician's Nerve': Medial epicondyle / Guyon's canal injury causes Claw hand (hyperextension at MCP, flexion at IP of ring & little fingers) + positive Froment's sign.",
                "Axillary Nerve (C5–C6) — surgical neck of humerus fracture: Flattened shoulder contour (deltoid atrophy) & regimental badge anaesthesia."
            ),
            clinicalPearl = "Ulnar paradox: A LOW ulnar nerve lesion at the wrist causes a more pronounced claw hand than a HIGH lesion at the elbow because FDP to the medial two fingers remains intact and flexes the DIP joints.",
            mnemonicTitle = "Classic Deformity Triad",
            mnemonicText = "Radial = Wrist Drop | Median = Ape Thumb / Hand of Benediction | Ulnar = Claw Hand.",
            linkedDiagramId = "diag_brachial_flow",
            vivaQuestions = listOf(
                "Explain the ulnar paradox.",
                "Which nerve is compressed inside the carpal tunnel?"
            )
        ),

        // 3. LOWER LIMB
        AnatomyNote(
            id = "ll_femoral_triangle",
            region = AnatomyRegion.LOWER_LIMB,
            title = "Femoral Triangle & Femoral Sheath",
            summary = "Key sub-inguinal anatomical landmark containing the femoral neurovascular bundle and femoral canal.",
            examTag = ExamTag.LONG_Q,
            keyPoints = listOf(
                "Base (Superior): Inguinal ligament stretching from ASIS to pubic tubercle.",
                "Lateral Boundary: Medial border of Sartorius muscle.",
                "Medial Boundary: Medial border of Adductor longus muscle.",
                "Apex: Meeting point of Sartorius & Adductor longus (continues into adductor/Hunter's canal).",
                "Floor (lateral to medial): Iliacus, Psoas major, Pectineus, Adductor longus.",
                "Contents (lateral → medial): Femoral Nerve (outside sheath), Femoral Artery, Femoral Vein, Femoral Canal (lymphatics + Cloquet's node)."
            ),
            clinicalPearl = "Femoral hernia passes through the femoral ring into the femoral canal (medial compartment of femoral sheath). It lies BELOW and LATERAL to the pubic tubercle and is more common in females due to a wider pelvis.",
            mnemonicTitle = "Femoral Triangle Contents",
            mnemonicText = "NAVL (Lateral → Medial): Nerve, Artery, Vein, Lymphatics (inside empty femoral canal space).",
            linkedDiagramId = "diag_femoral_plate",
            vivaQuestions = listOf(
                "Which content of the femoral triangle lies OUTSIDE the femoral sheath?",
                "How do you differentiate an inguinal hernia from a femoral hernia anatomically?"
            )
        ),
        AnatomyNote(
            id = "ll_knee_joint",
            region = AnatomyRegion.LOWER_LIMB,
            title = "Knee Joint: Ligaments & Locking Mechanism",
            summary = "Largest modified hinge synovial joint; intra-articular menisci, cruciate ligaments, and screw-home mechanism.",
            examTag = ExamTag.HIGH_YIELD,
            keyPoints = listOf(
                "Type: Compound condylar synovial joint (tibiofemoral + patellofemoral articulations).",
                "Anterior Cruciate Ligament (ACL): Prevents anterior displacement of tibia on femur (tested by Anterior Drawer / Lachman test).",
                "Posterior Cruciate Ligament (PCL): Prevents posterior displacement of tibia (tested by Posterior Drawer test).",
                "Medial Meniscus: C-shaped, firmly attached to tibial collateral ligament → torn ~10× more often than lateral meniscus.",
                "Lateral Meniscus: Nearly circular (O-shaped), separated from fibular collateral ligament by popliteus tendon.",
                "Locking (Terminal Extension): Medial femoral condyle rotates medially on fixed tibia; Unlocking is initiated by Popliteus muscle (lateral rotation of femur on fixed tibia)."
            ),
            clinicalPearl = "Unhappy Triad of O'Donoghue (valgus blow to flexed knee): simultaneous tear of Medial Collateral Ligament (MCL), Medial Meniscus, and Anterior Cruciate Ligament (ACL).",
            mnemonicTitle = "Unlocking Muscle",
            mnemonicText = "'Popliteus unlocks the knee' (lateral rotation of femur on fixed tibia when weight-bearing).",
            vivaQuestions = listOf(
                "Why is the medial meniscus injured more frequently than the lateral?",
                "Which tendon separates the lateral meniscus from the fibular collateral ligament?"
            )
        ),
        AnatomyNote(
            id = "ll_sciatic_veins",
            region = AnatomyRegion.LOWER_LIMB,
            title = "Sciatic Nerve & Great Saphenous Vein",
            summary = "Body's thickest nerve and longest superficial vein — indispensable for gluteal injections and clinical surgery.",
            examTag = ExamTag.SHORT_NOTE,
            keyPoints = listOf(
                "Sciatic Nerve (L4, L5, S1, S2, S3): Exits pelvis via greater sciatic foramen BELOW piriformis muscle.",
                "Lies midway between ischial tuberosity and greater trochanter; bifurcates at apex of popliteal fossa into Tibial & Common Peroneal nerves.",
                "Common Peroneal Nerve wraps around neck of fibula → injury causes Foot Drop (high-stepping gait).",
                "Great Saphenous Vein (GSV): Begins at medial end of dorsal venous arch, ascends 2.5 cm ANTERIOR to medial malleolus.",
                "Courses along medial thigh, pierces cribriform fascia at saphenous opening to drain into the femoral vein.",
                "Accompanied by saphenous nerve in the leg; contains 10–20 valves preventing venous reflux."
            ),
            clinicalPearl = "Intramuscular gluteal injections are always given in the UPPER OUTER quadrant of the buttock to stay clear of the sciatic nerve and superior gluteal vessels. Incompetent GSV valves cause varicose veins.",
            mnemonicTitle = "Safe IM Injection Site",
            mnemonicText = "Upper Outer Quadrant protects the Sciatic nerve running deep in the lower medial region.",
            vivaQuestions = listOf(
                "Where is the great saphenous vein palpated/cannulated at the ankle?",
                "Which muscle is the landmark for structures entering the gluteal region?"
            )
        ),

        // 4. THORAX
        AnatomyNote(
            id = "th_heart",
            region = AnatomyRegion.THORAX,
            title = "Heart: Chambers, Valves & Blood Supply",
            summary = "External orientation, right & left heart internals, conducting system, and coronary arteries for Paper II.",
            examTag = ExamTag.LONG_Q,
            keyPoints = listOf(
                "Apex: Formed exclusively by the Left Ventricle; lies in the left 5th intercostal space, 9 cm from midline (just medial to midclavicular line).",
                "Right Atrium: Receives SVC, IVC, and coronary sinus; shows crista terminalis separating smooth sinus venarum from rough pectinate wall; fossa ovalis on interatrial septum.",
                "Right Ventricle: Trabeculae carneae, moderator band (septomarginal trabecula carrying right bundle branch), tricuspid valve (3 cusps).",
                "Left Ventricle: Wall is 3× thicker than right ventricle; mitral (bicuspid) valve (2 cusps); aortic vestibule.",
                "Conducting System: SA node (pacemaker at SVC–RA junction) → AV node → Bundle of His → Right & Left bundle branches → Purkinje fibres.",
                "Coronary Arteries (branches of ascending aorta): Left coronary (LAD + Circumflex) & Right coronary (supplies SA node in ~60% & AV node in ~80%)."
            ),
            clinicalPearl = "The SA node is the natural pacemaker of the heart. Occlusion of the Left Anterior Descending (LAD) artery ('widowmaker') causes anterior wall myocardial infarction with referred pain along the medial left arm (T1–T2 dermatomes).",
            mnemonicTitle = "Right vs Left AV Valves",
            mnemonicText = "Try Before You Buy — Tricuspid (Right) before Bicuspid/Mitral (Left).",
            linkedDiagramId = "diag_heart_plate",
            vivaQuestions = listOf(
                "What is the moderator band and where is it located?",
                "Which coronary artery commonly supplies the SA and AV nodes?"
            )
        ),
        AnatomyNote(
            id = "th_lungs_pleura",
            region = AnatomyRegion.THORAX,
            title = "Lungs, Pleura & Bronchopulmonary Segments",
            summary = "Key anatomical differences between right & left lungs, root relations, pleural recesses, and surgical segments.",
            examTag = ExamTag.HIGH_YIELD,
            keyPoints = listOf(
                "Right Lung: Shorter, wider, heavier (~625 g); 3 lobes (Superior, Middle, Inferior), 2 fissures (oblique & horizontal); eparterial + hyparterial bronchi.",
                "Left Lung: Longer, narrower (~575 g); 2 lobes, 1 oblique fissure; cardiac notch & lingula present.",
                "Root of Lung (anterior → posterior): Pulmonary Vein, Pulmonary Artery, Bronchus (V-A-B).",
                "Pleural Recesses: Costodiaphragmatic recess (deepest at midaxillary line, ribs 8–10) & Costomediastinal recess — site for pleural effusion accumulation.",
                "Bronchopulmonary Segments: 10 in each lung (surgical & functional units aerated by a tertiary/segmental bronchus with its own artery)."
            ),
            clinicalPearl = "Inhaled foreign bodies most commonly enter the RIGHT principal bronchus because it is wider, shorter (2.5 cm), and more vertical than the left (5 cm). Thoracentesis is performed along the upper border of a rib to avoid the intercostal neurovascular bundle.",
            mnemonicTitle = "Intercostal Bundle (Top → Bottom)",
            mnemonicText = "VAN under every costal groove: Vein, Artery, Nerve.",
            vivaQuestions = listOf(
                "Why is thoracentesis done at the upper border of the lower rib?",
                "Give two reasons why aspirated objects enter the right lung."
            )
        ),
        AnatomyNote(
            id = "th_diaphragm",
            region = AnatomyRegion.THORAX,
            title = "Thoracoabdominal Diaphragm & Openings",
            summary = "Primary muscle of respiration, nerve supply, origins, and the three classic major hiatus vertebral levels.",
            examTag = ExamTag.VIVA,
            keyPoints = listOf(
                "Origin: Sternal (xiphoid), Costal (lower 6 ribs & costal cartilages), Lumbar (right crus L1–L3, left crus L1–L2, arcuate ligaments).",
                "Insertion: Trifoliate central tendon with no bony attachment.",
                "Motor Nerve Supply: Phrenic nerve (C3, C4, C5) — sole motor supply! Peripheral sensory: lower 6 intercostal nerves.",
                "Caval Opening (T8 level): Lies in central tendon; transmits Inferior Vena Cava & right phrenic nerve branches.",
                "Oesophageal Opening (T10 level): Muscular sling from right crus; transmits Oesophagus, right & left vagus nerves, oesophageal branches of left gastric artery.",
                "Aortic Opening (T12 level): Behind median arcuate ligament; transmits Abdominal Aorta, Thoracic Duct, Azygos vein."
            ),
            clinicalPearl = "During inspiration, diaphragmatic contraction widens the caval opening (aiding venous return), slightly compresses the oesophageal hiatus (preventing acid reflux), and does NOT compress the aortic opening.",
            mnemonicTitle = "Vertebral Levels of Major Openings",
            mnemonicText = "I Ate Ten Eggs At Twelve (letters = openings):\nT8 = Vena cava (8 letters) | T10 = Oesophagus (10 letters) | T12 = Aortic hiatus (12 letters).",
            linkedDiagramId = "diag_diaphragm_schema",
            vivaQuestions = listOf(
                "What happens to diaphragmatic irritation pain? (Referred to C3–C4 shoulder tip).",
                "Which crus forms the muscular sling around the oesophagus?"
            )
        ),

        // 5. ABDOMEN & PELVIS
        AnatomyNote(
            id = "ab_inguinal_canal",
            region = AnatomyRegion.ABDOMEN,
            title = "Inguinal Canal & Hernias",
            summary = "4 cm oblique intermuscular passage above the medial inguinal ligament — walls, rings, contents, and hernia types.",
            examTag = ExamTag.LONG_Q,
            keyPoints = listOf(
                "Extent: Deep inguinal ring (opening in fascia transversalis, midpoint of inguinal ligament) to Superficial inguinal ring (opening in external oblique aponeurosis, superolateral to pubic tubercle).",
                "Anterior Wall: External oblique aponeurosis (entire length) + Internal oblique muscle (lateral 1/3).",
                "Posterior Wall: Fascia transversalis (entire length) + Conjoint tendon (medial 1/3).",
                "Roof: Arched lower fibres of Internal oblique & Transversus abdominis muscles.",
                "Floor: Inguinal ligament + Lacunar ligament (medially).",
                "Contents: Spermatic cord (male) / Round ligament of uterus (female) + Ilioinguinal nerve."
            ),
            clinicalPearl = "Indirect Inguinal Hernia passes LATERAL to the inferior epigastric artery through the deep ring into the scrotum. Direct Inguinal Hernia bulges MEDIAL to the inferior epigastric artery through Hesselbach's triangle (posterior wall weakness).",
            mnemonicTitle = "Inguinal Canal Walls (MALT)",
            mnemonicText = "Roof: 2 Muscles | Anterior: 2 Aponeuroses | Floor: 2 Ligaments | Posterior: 2 Ts (Transversalis fascia + conjoint Tendon).",
            linkedDiagramId = "diag_abdomen_regions",
            vivaQuestions = listOf(
                "Define the boundaries of Hesselbach's triangle.",
                "Which structure differentiates direct from indirect inguinal hernia?"
            )
        ),
        AnatomyNote(
            id = "ab_stomach_liver",
            region = AnatomyRegion.ABDOMEN,
            title = "Stomach & Liver Essential Anatomy",
            summary = "Arterial supply along curvatures, stomach bed relations, hepatic ligaments, and portal triad composition.",
            examTag = ExamTag.HIGH_YIELD,
            keyPoints = listOf(
                "Stomach Arterial Supply: Lesser curvature (Left & Right gastric arteries), Greater curvature (Left & Right gastroepiploic arteries), Fundus (Short gastric arteries) — all from Coeliac trunk.",
                "Stomach Bed (posterior relations): Pancreas, splenic artery, left kidney, left suprarenal gland, spleen, transverse mesocolon, left crus of diaphragm.",
                "Liver Anatomical Lobes: Right, Left, Caudate (posterior), Quadrate (inferior) separated by falciform ligament, ligamentum teres & ligamentum venosum.",
                "Portal Triad (inside free edge of lesser omentum / hepatoduodenal ligament): Portal Vein (posterior), Proper Hepatic Artery (medial), Common Bile Duct (lateral).",
                "Portocaval Anastomosis Sites: Lower oesophagus (varices), umbilicus (caput medusae), anal canal (haemorrhoids), bare area of liver."
            ),
            clinicalPearl = "Pringle Manoeuvre: Compressing the free edge of the lesser omentum (anterior wall of epiploic foramen of Winslow) temporarily arrests bleeding from the hepatic artery and portal vein during liver surgery.",
            mnemonicTitle = "Portal Vein Formation",
            mnemonicText = "Portal vein = Splenic Vein + Superior Mesenteric Vein behind the neck of the pancreas (L1–L2).",
            vivaQuestions = listOf(
                "Name the three structures in the portal triad and their relative positions.",
                "Where does the lymph from the fundus of the stomach drain?"
            )
        ),
        AnatomyNote(
            id = "ab_kidney",
            region = AnatomyRegion.ABDOMEN,
            title = "Kidneys: Coverings & Relations",
            summary = "Retroperitoneal bean-shaped organs spanning T12–L3; fascial coverings, hilar arrangement, and right vs left height.",
            examTag = ExamTag.SHORT_NOTE,
            keyPoints = listOf(
                "Position: Retroperitoneal along T12–L3. The RIGHT kidney sits slightly lower than the left due to the large right lobe of the liver.",
                "Coverings (inside → out): Fibrous capsule, Perinephric fat, Renal fascia (Gerota's fascia), Paranephric fat.",
                "Hilum Contents (anterior → posterior): Renal Vein, Renal Artery, Renal Pelvis (V-A-P).",
                "Posterior Relations (both sides): Diaphragm, psoas major, quadratus lumborum, transversus abdominis, 12th rib (plus 11th rib on left).",
                "Right Anterior Relations: Suprarenal gland, liver, 2nd part of duodenum, hepatic flexure of colon."
            ),
            clinicalPearl = "The LEFT renal vein is longer than the right and passes between the abdominal aorta and superior mesenteric artery ('nutcracker' zone). The left gonadal vein drains directly into the left renal vein (explaining why varicocele is far more common on the left side).",
            mnemonicTitle = "Hilum Order (Front → Back)",
            mnemonicText = "V-A-P: Vein, Artery, Pelvis (exact mirror of lung root anterior-to-posterior order V-A-B!).",
            vivaQuestions = listOf(
                "Why is the left kidney slightly higher than the right?",
                "Why is varicocele more prevalent on the left side?"
            )
        ),

        // 6. HEAD, NECK & NEUROANATOMY
        AnatomyNote(
            id = "hn_brain_stem",
            region = AnatomyRegion.HEAD_NECK,
            title = "Brain: Midsagittal Structures & Circle of Willis",
            summary = "Major prosencephalon, brainstem, cerebellum anatomy, and collateral arterial anastomosis at the base of the brain.",
            examTag = ExamTag.LONG_Q,
            keyPoints = listOf(
                "Corpus Callosum: Largest commissural white-matter tract uniting both cerebral hemispheres (Rostrum, Genu, Body, Splenium).",
                "Thalamus: Major sensory relay station (except olfaction) forming the lateral wall of the 3rd ventricle.",
                "Pituitary Gland (Hypophysis Cerebri): Rests in sella turcica of sphenoid bone; directly inferior to optic chiasma.",
                "Brainstem (superior → inferior): Midbrain (CN III, IV), Pons (CN V–VIII), Medulla Oblongata (CN IX–XII).",
                "Cerebellum: Shows characteristic white-matter branching pattern ('Arbor Vitae'); coordinates balance, tone, and fine motor precision.",
                "Circle of Willis: Formed by ACA (×2), Anterior Communicating, ICA (×2), Posterior Communicating (×2), and PCA (×2) around interpeduncular fossa."
            ),
            clinicalPearl = "A berry aneurysm at the junction of the Anterior Communicating Artery or Posterior Communicating Artery can compress the optic chiasma (bitemporal hemianopia) or oculomotor nerve CN III (eye 'down and out' with ptosis & dilated pupil).",
            mnemonicTitle = "Brainstem Cranial Nerve Rule",
            mnemonicText = "Midbrain = 3, 4 | Pons = 5, 6, 7, 8 | Medulla = 9, 10, 11, 12 (Olfactory I & Optic II attach directly to forebrain).",
            linkedDiagramId = "diag_brain_plate",
            vivaQuestions = listOf(
                "Name the 4 parts of the corpus callosum from anterior to posterior.",
                "Which artery is NOT part of the Circle of Willis? (Middle Cerebral Artery)."
            )
        ),
        AnatomyNote(
            id = "hn_cranial_nerves",
            region = AnatomyRegion.HEAD_NECK,
            title = "The 12 Cranial Nerves Overview",
            summary = "High-yield classification table of all 12 cranial nerves: modalities, skull foramina, and hallmark lesions.",
            examTag = ExamTag.HIGH_YIELD,
            keyPoints = listOf(
                "CN I Olfactory (Sensory): Cribriform plate → anosmia in ethmoid fractures.",
                "CN II Optic (Sensory): Optic canal → visual field defects / blindness.",
                "CN III Oculomotor (Motor): Superior orbital fissure → ptosis, dilated pupil, down-and-out gaze.",
                "CN IV Trochlear (Motor): Superior orbital fissure → supplies Superior Oblique (SO4); weakest/longest intracranial course.",
                "CN V Trigeminal (Mixed): V1 Sup. orbital fissure, V2 Foramen rotundum, V3 Foramen ovale → facial sensation & mastication.",
                "CN VI Abducent (Motor): Sup. orbital fissure → Lateral Rectus (LR6); medial squint on palsy.",
                "CN VII Facial (Mixed): Internal acoustic meatus → Stylomastoid foramen → Bell's palsy (LMN ipsilateral total facial paralysis).",
                "CN VIII Vestibulocochlear (Sensory), CN IX Glossopharyngeal (Mixed), CN X Vagus (Mixed), CN XI Accessory (Motor), CN XII Hypoglossal (Motor → tongue deviates TO side of lesion)."
            ),
            clinicalPearl = "Extraocular Muscle Rule: LR6 SO4 R3 — Lateral Rectus by CN VI, Superior Oblique by CN IV, Remaining muscles (MR, IR, SR, IO, LPS) by CN III.",
            mnemonicTitle = "Sensory / Motor / Both",
            mnemonicText = "Some Say Marry Money But My Brother Says Big Brains Matter Most (I–XII: S,S,M,M,B,M,B,S,B,B,M,M).",
            vivaQuestions = listOf(
                "Which cranial nerve exits from the stylomastoid foramen?",
                "On hypoglossal nerve palsy, which side does the protruded tongue deviate toward?"
            )
        ),
        AnatomyNote(
            id = "hn_thyroid_scalp",
            region = AnatomyRegion.HEAD_NECK,
            title = "Scalp Layers & Thyroid Gland",
            summary = "Five surgical layers of the scalp ('SCALP') and the thyroid gland's capsule, blood supply, and nerve relations.",
            examTag = ExamTag.VIVA,
            keyPoints = listOf(
                "SCALP Layers: Skin, Connective tissue (dense vascular layer), Aponeurosis (galea aponeurotica), Loose areolar tissue ('dangerous area'), Pericranium.",
                "Dangerous Area of Scalp: Loose areolar layer contains emissary veins connecting scalp veins directly to intracranial dural venous sinuses.",
                "Thyroid Gland Level: C5, C6, C7, T1; two lobes united by isthmus lying across 2nd–4th tracheal rings.",
                "Blood Supply: Superior thyroid artery (branch of External Carotid) & Inferior thyroid artery (branch of Thyrocervical trunk).",
                "Critical Nerve Relations: External laryngeal nerve lies close to superior thyroid artery; Recurrent laryngeal nerve (RLN) lies close to inferior thyroid artery."
            ),
            clinicalPearl = "During thyroidectomy, ligate the superior thyroid artery CLOSE to the gland (sparing external laryngeal nerve) and the inferior thyroid artery AWAY from the gland (sparing recurrent laryngeal nerve, whose injury causes hoarseness/aphonia).",
            mnemonicTitle = "Scalp Layers",
            mnemonicText = "S-C-A-L-P: Skin, Connective tissue, Aponeurosis, Loose areolar tissue, Pericranium.",
            vivaQuestions = listOf(
                "Why do scalp wounds bleed profusely?",
                "Which layer of the scalp is known as the 'dangerous layer' and why?"
            )
        )
    )
}
