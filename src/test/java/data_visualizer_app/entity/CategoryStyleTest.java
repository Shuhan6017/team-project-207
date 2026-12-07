package data_visualizer_app.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CategoryStyleTest {
  @Test
  void validStyleIsStoredWithUpperCaseColour() {
    final CategoryStyle style = new CategoryStyle("1", "#0000ff", MarkerShape.CIRCLE);

    assertEquals("1", style.getCategory());
    assertEquals("#0000FF", style.getColourHex());
    assertEquals(MarkerShape.CIRCLE, style.getShape());
  }

  @Test
  void blankCategoryIsRejected() {
    final IllegalArgumentException error =
        assertThrows(
            IllegalArgumentException.class,
            () -> new CategoryStyle("  ", "#0000FF", MarkerShape.CIRCLE));

    assertEquals("Category cannot be empty.", error.getMessage());
  }

  @Test
  void missingShapeIsRejected() {
    final IllegalArgumentException error =
        assertThrows(IllegalArgumentException.class, () -> new CategoryStyle("1", "#0000FF", null));

    assertEquals("Shape cannot be empty.", error.getMessage());
  }
}
