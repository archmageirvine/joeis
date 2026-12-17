package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A108159 Numbers n such that (initial n digits of decimal expansion of 1/243)-1 is prime.
 * @author Georg Fischer
 */
public class A108159 extends FiniteSequence {

  /** Construct the sequence. */
  public A108159() {
    super(1, BRIEF, new Z[0]);
    Z power = Z.ONE;
    for (int n = 1; size() < 3; ++n) {
      power = power.multiply(10);
      if (n >= 3 && power.divide(243).subtract(1).bigIntegerValue().isProbablePrime(100)) {
        add(Z.valueOf(n));
      }
    }
  }
}
