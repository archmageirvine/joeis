package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323152 a(n) = 1 if sigma(n) is divisible by all proper divisors of n, 0 otherwise.
 * @author Gregory Morse
 */
public class A323152 extends LambdaSequence {

  /** Construct the sequence. */
  public A323152() {
    super(1, n -> {
      final Z sigma = Functions.SIGMA1.z(n);
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.equals(Z.valueOf(n)) && !sigma.mod(d).isZero()) {
          return Z.ZERO;
        }
      }
      return Z.ONE;
    });
  }
}
