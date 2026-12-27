package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A154818 Numbers k such that k^4 contains every digit exactly twice.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A154818 extends FiniteSequence {

  private static boolean isBalanced(final String s, final int repeat) {
    final int[] counts = new int[10];
    for (int k = 0; k < s.length(); ++k) {
      if (++counts[s.charAt(k) - '0'] > repeat) {
        return false;
      }
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param exponent power to test
   * @param repeat multiplicity of each digit
   */
  protected A154818(final int exponent, final int repeat) {
    super(1, FINITE, new Z[0]);
    final Z limit = Z.TEN.pow(10 * repeat);
    final int lo = limit.divide(10).subtract(1).root(exponent).intValueExact();
    final int hi = limit.subtract(1).root(exponent).intValueExact();
    // The sum of the digits is a multiple of 9.
    for (int k = lo - lo % 3 + 3; k <= hi; k += 3) {
      if (isBalanced(Z.valueOf(k).pow(exponent).toString(), repeat)) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A154818() {
    this(4, 2);
  }
}
