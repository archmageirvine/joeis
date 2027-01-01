package irvine.oeis.a231;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A231333 a(n) = lcm_{p is a prime divisor of n} (n/p - 1).
 * @author Gregory Morse
 */
public class A231333 extends LambdaSequence {

  /** Construct the sequence. */
  public A231333() {
    super(1, n -> {
      Z res = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        res = res.lcm(n / p.longValue() - 1);
      }
      return res;
    });
  }
}
