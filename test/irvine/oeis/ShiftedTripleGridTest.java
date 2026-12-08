package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BinaryTripleGridSequence.Layout;
import junit.framework.TestCase;

/**
 * Tests the forbidden-word frontier against literal small arrays.
 * @author Gregory Morse
 */
public class ShiftedTripleGridTest extends TestCase {

  private static boolean forbidden(final int a, final int b, final int c, final boolean repeated) {
    return b == c + 1 && a == (repeated ? b : c);
  }

  private static long literal(final int[] a, final int pos, final int width,
                              final int alphabet, final boolean repeated) {
    if (pos == a.length) {
      return 1;
    }
    long count = 0;
    for (int q = 0; q < alphabet; ++q) {
      if ((pos % width < 2 || !forbidden(a[pos - 2], a[pos - 1], q, repeated))
        && (pos < 2 * width || !forbidden(-a[pos - 2 * width], -a[pos - width], -q, repeated))) {
        a[pos] = q;
        count += literal(a, pos + 1, width, alphabet, repeated);
      }
    }
    return count;
  }

  public void testLiteral() {
    for (final boolean repeated : new boolean[] {false, true}) {
      for (int alphabet = 3; alphabet <= 4; ++alphabet) {
        final ShiftedTripleGrid grid = new ShiftedTripleGrid(alphabet, repeated);
        for (int h = 2; h <= 3; ++h) {
          for (int w = 2; w <= 3; ++w) {
            assertEquals(Z.valueOf(literal(new int[h * w], 0, w, alphabet, repeated)), grid.rectangle(h, w));
          }
        }
      }
    }
  }

  public void testCarries() {
    final int height = 40;
    final int diagonal = height + 2;
    final int offset = (diagonal - 1) * diagonal / 2 + height;
    for (final boolean repeated : new boolean[] {false, true}) {
      final Sequence binary = new BinaryTripleGridSequence(offset, Layout.ANTIDIAGONAL,
        repeated ? 64 : 4, repeated ? 2 : 32);
      final Z expected = binary.next();
      assertTrue(expected.bitLength() > 63);
      assertEquals(expected, new ShiftedTripleGrid(2, repeated).rectangle(height, 3));
    }
  }
}
