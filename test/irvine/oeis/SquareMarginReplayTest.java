package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check symmetric square margins by literal enumeration of off-diagonal entries.
 * @author Gregory Morse
 */
public class SquareMarginReplayTest extends TestCase {

  private boolean square(final int n) {
    if (n < 0) {
      return false;
    }
    final int r = (int) Math.sqrt(n);
    return r * r == n;
  }

  public void testSideThree() {
    for (final int margin : new int[] {25, 26, 27, 34, 49, 64, 81}) {
      int count = 0;
      for (int a = 0; a * a <= margin; ++a) {
        for (int b = 0; b * b <= margin; ++b) {
          for (int c = 0; c * c <= margin; ++c) {
            if (square(margin - a * a - b * b) && square(margin - a * a - c * c) && square(margin - b * b - c * c)) {
              ++count;
            }
          }
        }
      }
      final Sequence seq = new SymmetricSquareMatrixMarginSequence(3, margin, SymmetricSquareMatrixMarginSequence.Symmetry.MAIN_DIAGONAL);
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
