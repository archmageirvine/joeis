package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a045.A045824;
import irvine.oeis.a319.A319408;
import irvine.oeis.a372.A372063;
import junit.framework.TestCase;

/**
 * Independent small-index checks for pointwise sequence transforms.
 * @author Gregory Morse
 */
public class ExactPointwiseTest extends TestCase {

  public void testRunExpansion() {
    final Sequence sequence = new A319408();
    for (int n = 1; n <= 1024; ++n) {
      final String input = Integer.toBinaryString(n);
      final StringBuilder output = new StringBuilder();
      for (int k = 0; k < input.length(); ++k) {
        final char bit = input.charAt(k);
        output.append(bit);
        if (k == 0 || input.charAt(k - 1) != bit) {
          output.append(bit);
        }
      }
      final int diff = Integer.parseInt(output.toString(), 2) - n;
      assertEquals(0, diff & 1);
      assertEquals(Z.valueOf(diff / 2), sequence.next());
    }
  }

  public void testDeepHole() {
    final Sequence sequence = new A045824();
    // At squared distance 2 there are two points in each Cartesian direction.
    assertEquals(Z.valueOf(2 * 24 / 16), sequence.next());
    // For squared distance 3 the odd coordinates contribute even-parity half choices.
    assertEquals(Z.ONE.shiftLeft(12 - 4), sequence.next());
  }

  public void testPrimeRunDifferenceStartsWithAgreement() {
    final Sequence sequence = new A372063();
    // Both rules admit: 1, 2, 4, 3, 6. There is no smaller legal choice at any stage.
    for (int k = 0; k < 5; ++k) {
      assertEquals(Z.ZERO, sequence.next());
    }
  }
}
