//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.xr.scenecore.GltfModel
//import androidx.xr.scenecore.GltfModelEntity
//import androidx.xr.scenecore.SpatialCapability
//import io.github.sceneview.Scene
//import io.github.sceneview.rememberEngine
//import io.github.sceneview.rememberView
//import io.github.sceneview.rememberScene
//import io.github.sceneview.rememberModelLoader
//import io.github.sceneview.node.ModelNode
//import io.github.sceneview.rememberCameraNode
//import io.github.sceneview.math.Position
//import java.nio.file.Paths
//
//
//
//@Composable
//fun Globe3D(
//    modifier: Modifier = Modifier
//) {
//    val engine = rememberEngine() // Créer le moteur filament
//    val view = rememberView(engine) //Surface où la 3D sera affiché
//    val scene = rememberScene(engine) //Contient tous les objets 3D(globe , lumières , etc.)
//
//    // Créer le ModelLoader
//    val modelLoader = rememberModelLoader(engine)
//
//    // Charger le modèle GLB (depuis "assets/globe.glb")
//    val modelInstance = modelLoader.createModelInstance(
//        assetFileLocation = "models/globe.glb"
//    )
//
//    val cameraNode = rememberCameraNode(engine).apply {//Caméra 3D
//        position = Position(z = 3.5f)
//    }
//
//    Scene(
//        modifier = modifier.fillMaxSize(),
//        engine = engine,
//        view = view,
//        scene = scene,
//        cameraNode = cameraNode,
//        childNodes = listOf(
//            // ModelNode doit recevoir un modelInstance
//            ModelNode(
//                modelInstance = modelInstance
//            )
//        )
//    )
//}
package com.example.projethorloge

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.sceneview.Scene
import io.github.sceneview.math.Position
import io.github.sceneview.node.ModelNode
import io.github.sceneview.node.Node
import io.github.sceneview.rememberCameraNode
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelLoader
import io.github.sceneview.rememberScene

@Composable
fun Globe3D(modifier: Modifier = Modifier) {
    // Hooks de SceneView pour obtenir le moteur, le chargeur et la scène
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    val scene = rememberScene(engine)

    // On crée une liste d'état pour contenir nos objets 3D (nœuds).
    // C'est la manière moderne de faire, au lieu de scene.addChild().
    val childNodes = remember { mutableStateListOf<Node>() }

    // Configuration de la caméra pour qu'elle regarde le globe
    val cameraNode = rememberCameraNode(engine).apply {
        position = Position(z = 4f) // On recule un peu la caméra pour voir le globe
    }

    // LaunchedEffect est essentiel. Il charge le modèle en arrière-plan sans bloquer l'UI.
    LaunchedEffect(Unit) {
        // Chargement du modèle depuis le dossier "assets"
        val modelInstance = modelLoader.createModelInstance(
            // IMPORTANT : Assurez-vous d'avoir ce fichier dans app/src/main/assets/models/
            assetFileLocation = "models/globe.glb"
        )

        // On crée le noeud du modèle seulement si le chargement a réussi
        if (modelInstance != null) {
            val modelNode = ModelNode(
                modelInstance = modelInstance,
                // Ajustez la taille du globe si nécessaire
                scaleToUnits = 2f
            ).apply {
                // Permet à l'utilisateur de faire tourner/zoomer avec les doigts
                isEditable = true
            }
            // *** CORRECTION : On ajoute le nœud à notre liste, PAS à la scène directement ***
            childNodes.add(modelNode)
        }
    }

    // Le composable "Scene" qui affiche le tout
    Scene(
        modifier = modifier.fillMaxSize(),
        engine = engine,
        scene = scene,
        cameraNode = cameraNode,
        // On passe la liste des nœuds à afficher directement ici
        childNodes = childNodes
    )
}

@Preview
@Composable
fun Globe3DPreview() {
    Globe3D()
}




