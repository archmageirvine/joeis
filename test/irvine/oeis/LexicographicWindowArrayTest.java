package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the window counter on small exact rectangles and boundary cases.
 * @author Gregory Morse
 */
public class LexicographicWindowArrayTest extends TestCase {

  public void testA184548() {
    final LexicographicWindowArray array = new LexicographicWindowArray(1, 3, 3, 2);
    for (final long expected : new long[] {45, 89, 89, 147, 193, 147}) {
      assertEquals(Z.valueOf(expected), array.next());
    }
  }

  public void testA184574() {
    final LexicographicWindowArray array = new LexicographicWindowArray(1, 3, 3, 4);
    assertEquals(Z.valueOf(14178), array.matrixElement(3, 3));
    assertEquals(Z.valueOf(102445), array.matrixElement(3, 4));
    assertEquals(Z.valueOf(102445), array.matrixElement(4, 3));
    assertEquals(Z.valueOf(993538), array.matrixElement(4, 4));
  }

  public void testNoWindow() {
    final LexicographicWindowArray array = new LexicographicWindowArray(1, 3, 3, 5);
    assertEquals(Z.FIVE.pow(14), array.matrixElement(2, 7));
    assertEquals(Z.FIVE.pow(14), array.matrixElement(7, 2));
  }
}
