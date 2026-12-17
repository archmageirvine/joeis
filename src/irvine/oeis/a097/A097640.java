package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A097640 Numbers n such that n=(d_1+d_2+...+d_k)*prime(d_1+d_2+...+d_k) where d_1 d_2 ... d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A097640 extends FiniteSequence {

  /** Construct the sequence. */
  public A097640() {
    super(1, FINITE, new Z[0]);
    // For s >= 2, prime(s) <= s^2. For k >= 7 digits, (9k)^3 < 10^(k-1).
    for (int s = 1; s <= 6 * 9; ++s) {
      final Z n = Functions.PRIME.z(s).multiply(s);
      if (Functions.DIGIT_SUM.i(n) == s) {
        add(n);
      }
    }
  }
}
