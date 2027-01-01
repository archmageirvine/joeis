package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328456 LCM of the prime indices of 2n + 1, all minus 1; a(0) = 0.
 * @author Gregory Morse
 */
public class A328456 extends LambdaSequence {

  /** Construct the sequence. */
  public A328456() {
    super(0, n -> {
      if (n == 0) {
        return Z.ZERO;
      }
      Z lcm = Z.ONE;
      for (final Z p : Jaguar.factor(2 * n + 1).toZArray()) {
        lcm = lcm.lcm(Functions.PRIME_PI.z(p).subtract(1));
      }
      return lcm;
    });
  }
}
