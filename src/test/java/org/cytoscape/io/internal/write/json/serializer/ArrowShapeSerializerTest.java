package org.cytoscape.io.internal.write.json.serializer;

import static org.junit.Assert.assertEquals;

import java.io.StringWriter;

import org.cytoscape.view.presentation.property.ArrowShapeVisualProperty;
import org.cytoscape.view.presentation.property.values.ArrowShape;
import org.junit.Test;

import com.fasterxml.jackson.core.JsonFactory;

public class ArrowShapeSerializerTest {

	private static ArrowShape arrow(String name) {
		return new ArrowShape() {
			@Override public String getDisplayName() { return name; }
			@Override public String getSerializableString() { return name; }
			@Override public boolean isFilled() { return true; }
		};
	}

	private static String write(ArrowShape a) throws Exception {
		var out = new StringWriter();
		try (var gen = new JsonFactory().createGenerator(out)) {
			new ArrowShapeSerializer().serialize(a, gen, null);
		}
		return out.toString().replace("\"", "");
	}

	@Test
	public void testExistingArrows() throws Exception {
		assertEquals("tee", write(ArrowShapeVisualProperty.T));
		assertEquals("triangle", write(ArrowShapeVisualProperty.DELTA));
		assertEquals("none", write(ArrowShapeVisualProperty.NONE));
	}

	@Test
	public void testMimArrows() throws Exception {
		assertEquals("none", write(arrow("MIM_CLEAVAGE")));
		assertEquals("none", write(arrow("MIM_BRANCHING_LEFT")));
		assertEquals("none", write(arrow("MIM_BRANCHING_RIGHT")));
		assertEquals("triangle", write(arrow("MIM_TRANSCRIPTION_TRANSLATION")));
	}
}
