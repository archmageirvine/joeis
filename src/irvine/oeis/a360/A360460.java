package irvine.oeis.a360;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360460 Two times the median of the unordered prime signature of n; a(1) = 1.
 * @author Gregory Morse
 */
public class A360460 extends LambdaSequence {

  private static Z median(final long n) {
    final int[] e = FactorUtils.sortedPrimeSignature(Z.valueOf(n));
    return e.length == 0 ? Z.ONE : Z.valueOf(e[(e.length - 1) / 2] + e[e.length / 2]);
  }

  /** Construct the sequence. */
  public A360460() {
    super(1, A360460::median);
  }
}
