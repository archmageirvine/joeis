package irvine.oeis.a320;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A320390 Prime signature of n (sorted in decreasing order), concatenated.
 * @author Gregory Morse
 */
public class A320390 extends LambdaSequence {

  private static Z concatenate(final long n) {
    final int[] exponents = FactorUtils.sortedPrimeSignature(Z.valueOf(n));
    final StringBuilder sb = new StringBuilder("0");
    for (int k = exponents.length - 1; k >= 0; --k) {
      sb.append(exponents[k]);
    }
    return new Z(sb);
  }

  /** Construct the sequence. */
  public A320390() {
    super(1, A320390::concatenate);
  }
}
