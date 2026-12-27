package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259674 Numbers n such that the sum of the divisors of n equals the third power of the sum of the digits of n.
 * @author Georg Fischer, Gregory Morse
 */
public class A259674 extends FiniteSequence {

  /** Construct the sequence. */
  public A259674() {
    super(1, FINITE, new Z[0]);
    // For d >= 7 digits, (9*d)^3 < 10^(d-1).
    final int[] sigma = new int[54 * 54 * 54 + 1];
    for (int n = 1; n < sigma.length; ++n) {
      for (int k = n; k < sigma.length; k += n) {
        sigma[k] += n;
      }
      final int s = Functions.DIGIT_SUM.i(n);
      if (s * s * s == sigma[n]) {
        add(Z.valueOf(n));
      }
    }
  }
}
