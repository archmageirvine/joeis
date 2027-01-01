package irvine.oeis.a173;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A173614 a(n) = lcm_{p is prime and divisor of n} p-1.
 * @author Gregory Morse
 */
public class A173614 extends LambdaSequence {

  /** Construct the sequence. */
  public A173614() {
    super(2, n -> {
      Z res = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        res = res.lcm(p.subtract(1));
      }
      return res;
    });
  }
}
