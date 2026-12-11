package org.cytoscape.io.internal.write.json.serializer;

import static org.junit.Assert.assertEquals;

import org.cytoscape.view.presentation.property.NodeShapeVisualProperty;
import org.cytoscape.view.presentation.property.values.NodeShape;
import org.junit.Test;

public class ShapeSerializerTest {

	private static NodeShape shape(String name) {
		return new NodeShape() {
			@Override public String getDisplayName() { return name; }
			@Override public String getSerializableString() { return name; }
		};
	}

	@Test
	public void testDesktopShapes() {
		assertEquals("rectangle", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.RECTANGLE));
		assertEquals("round-rectangle", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.ROUND_RECTANGLE));
		assertEquals("triangle", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.TRIANGLE));
		assertEquals("rhomboid", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.PARALLELOGRAM));
		assertEquals("diamond", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.DIAMOND));
		assertEquals("ellipse", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.ELLIPSE));
		assertEquals("hexagon", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.HEXAGON));
		assertEquals("octagon", ShapeSerializer.toCytoscapeJs(NodeShapeVisualProperty.OCTAGON));
		assertEquals("vee", ShapeSerializer.toCytoscapeJs(shape("VEE")));
	}

	@Test
	public void testRoundedAndNewShapes() {
		String[][] cases = {
			{ "ROUND_TRIANGLE", "round-triangle" }, { "ROUND_DIAMOND", "round-diamond" },
			{ "PENTAGON", "pentagon" }, { "ROUND_PENTAGON", "round-pentagon" },
			{ "ROUND_HEXAGON", "round-hexagon" }, { "HEPTAGON", "heptagon" },
			{ "ROUND_HEPTAGON", "round-heptagon" }, { "ROUND_OCTAGON", "round-octagon" },
			{ "TAG", "tag" }, { "ROUND_TAG", "round-tag" },
		};
		for (String[] c : cases)
			assertEquals(c[0], c[1], ShapeSerializer.toCytoscapeJs(shape(c[0])));
	}

	@Test
	public void testUnknownAndNull() {
		assertEquals("ellipse", ShapeSerializer.toCytoscapeJs(null));
		assertEquals("rectangle", ShapeSerializer.toCytoscapeJs(shape("SOME_APP_SHAPE")));
	}
}
