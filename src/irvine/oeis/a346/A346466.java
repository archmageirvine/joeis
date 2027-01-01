package irvine.oeis.a346;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346466 The least common multiple of all divisors d of n-1 such that d+1 is a prime divisor of n; a(1) = 1.
 * @author Gregory Morse
 */
public class A346466 extends LambdaSequence {

  /** Construct the sequence. */
  public A346466() {
    super(1, n -> {
      Z lcm = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        final Z d = p.subtract(1);
        if (Z.valueOf(n - 1).mod(d).isZero()) {
          lcm = lcm.lcm(d);
        }
      }
      return lcm;
    });
  }
}
