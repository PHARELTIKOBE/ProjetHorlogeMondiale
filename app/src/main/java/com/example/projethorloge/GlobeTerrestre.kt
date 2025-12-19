import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.tooling.preview.Preview
import io.github.sceneview.Scene
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberView
import io.github.sceneview.rememberScene
import io.github.sceneview.rememberModelLoader
import io.github.sceneview.node.ModelNode
import io.github.sceneview.rememberCameraNode
import io.github.sceneview.math.Position
import io.github.sceneview.loaders.ModelLoader

@Composable
fun Globe3D(
    modifier: Modifier = Modifier
) {
    val engine = rememberEngine()
    val view = rememberView(engine)
    val scene = rememberScene(engine)

    // Créer le ModelLoader
    val modelLoader = rememberModelLoader(engine)

    // Charger le modèle GLB (depuis "assets/globe.glb")
    val modelInstance = modelLoader.createModelInstance(
        assetFileLocation = "globe.glb"
    )

    val cameraNode = rememberCameraNode(engine).apply {
        position = Position(z = 3.5f)
    }

    Scene(
        modifier = modifier.fillMaxSize(),
        engine = engine,
        view = view,
        scene = scene,
        cameraNode = cameraNode,
        childNodes = listOf(
            // ModelNode doit recevoir un modelInstance
            ModelNode(
                modelInstance = modelInstance
            )
        )
    )
}


@Preview
@Composable
fun Globe3DPreview() {
    Globe3D()
}