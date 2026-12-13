package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351517 a(n) = Product_{p|n, p prime} p^(pi(p) mod 2).
 * @author Gregory Morse
 */
public class A351517 extends LambdaSequence {

  static Z part(final Z n, final boolean odd) {
    Z result = Z.ONE;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (Functions.PRIME_PI.z(p).isOdd() == odd) {
        result = result.multiply(p);
      }
    }
    return result;
  }

  /** Construct the sequence. */
  public A351517() {
    super(1, n -> part(Z.valueOf(n), true));
  }
}
