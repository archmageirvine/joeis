package irvine.oeis.a244;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A244193 Numbers n such that the difference between the greatest prime divisor of n and the sum of the other distinct prime divisors is equal to +-1.
 * @author Gregory Morse
 */
public class A244193 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A244193() {
    super(1, 2, n -> {
      final Z[] p = Jaguar.factor(n).toZArray();
      long diff = p[p.length - 1].longValue();
      for (int k = 0; k < p.length - 1; ++k) {
        diff -= p[k].longValue();
      }
      return Math.abs(diff) == 1;
    });
  }
}
