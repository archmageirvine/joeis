package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for antidiagonal ranked-block arrays.
 * @author Gregory Morse
 */
public class RankedBlockArrayTest extends TestCase {

  public void testEqualZeroScores() {
    final RankedBlockArray a = new RankedBlockArray(2, false, 0, 0, 0, 0);
    for (int diagonal = 2; diagonal <= 6; ++diagonal) {
      for (int i = 1; i < diagonal; ++i) {
        assertEquals(Z.TWO.pow((i + 1) * (diagonal - i + 1)), a.next());
      }
    }
  }

  public void testAdjacentZeroScores() {
    final RankedBlockArray a = new RankedBlockArray(3, true, 0, 0, 0, 0);
    assertEquals(Z.valueOf(81), a.next());
    for (int k = 0; k < 10; ++k) {
      assertEquals(Z.ZERO, a.next());
    }
  }

  public void testExtremumMatchesGeneralTransfer() {
    for (int q = 2; q <= 4; ++q) {
      for (int w = 2; w <= 4; ++w) {
        final Sequence fast = new EqualMaximumBlockSequence(w, q);
        final Sequence general = new EqualRankedBlockSequence(w, q, 0, 0, 0, 1);
        for (int h = 2; h <= 6; ++h) {
          assertEquals(general.next(), fast.next());
        }
      }
    }
  }
}
