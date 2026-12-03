package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a112.A112395;
import irvine.oeis.a230.A230892;
import irvine.oeis.a317.A317504;
import irvine.oeis.transform.AffineSubsequence;
import junit.framework.TestCase;

/**
 * Boundary checks for the weighted-step, rolling-digit, palindrome, and affine families.
 * @author Gregory Morse
 */
public class VerifiedFamiliesTest extends TestCase {

  private static final class TestAffineSubsequence extends AffineSubsequence {
    private TestAffineSubsequence() {
      super(1, new A000027(), 3, -1);
    }
  }

  public void testAffineIndices() {
    final Sequence seq = new TestAffineSubsequence();
    assertEquals(1, seq.getOffset());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.FIVE, seq.next());
    assertEquals(Z.EIGHT, seq.next());
  }

  public void testWeightedSteps() {
    final A317504 seq = new A317504();
    assertEquals(Z.ZERO, seq.triangleElement(2, 1));
    assertEquals(Z.NEG_ONE, seq.triangleElement(3, 1));
    final long[] expected = {1, 2, 4, 8, -1, 16, -4};
    for (final long value : expected) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testRollingDigits() {
    final Sequence seq = new A112395();
    for (int k = 0; k < 9; ++k) {
      assertEquals(Z.ZERO, seq.next());
    }
    final long[] expected = {1, 1, 2, 4, 8, 16, 23, 28, 37, 44};
    for (final long value : expected) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testLeadingZero() {
    final Sequence seq = new A230892();
    assertEquals(Z.ZERO, seq.next());
    // The digits of 0 and 2 give 010, which is not a proper palindrome.
    assertEquals(Z.THREE, seq.next());
    assertEquals(Z.ONE, seq.next());
  }
}
