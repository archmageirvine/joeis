package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A350709 Modified Sisyphus function of order 3: a(n) is the concatenation of the number of digits in n with the number of digits of n congruent to k modulo 3 for each k from 0 to 2 in turn.
 * @author Gregory Morse
 */
public class A350709 extends LambdaSequence {

  /**
   * Construct the sequence of digit counts by residue.
   * @param modulus modulus for the digit residues
   */
  protected A350709(final int modulus) {
    super(0, n -> describe(n, modulus));
  }

  /** Construct the sequence. */
  public A350709() {
    this(3);
  }

  private static Z describe(final long n, final int modulus) {
    final int[] digits = ZUtils.digitCounts(n);
    final int[] residues = new int[modulus];
    int total = 0;
    for (int d = 0; d < digits.length; ++d) {
      total += digits[d];
      residues[d % modulus] += digits[d];
    }
    final StringBuilder s = new StringBuilder().append(total);
    for (final int count : residues) {
      s.append(count);
    }
    return new Z(s);
  }
}
