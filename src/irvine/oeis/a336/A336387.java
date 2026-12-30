package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336387 Number of prime divisors of n that do not divide sigma(n); a(1) = 0.
 * @author Gregory Morse
 */
public class A336387 extends LambdaSequence {

  /** Construct the sequence. */
  public A336387() {
    super(1, n -> {
      final Z sigma = Functions.SIGMA1.z(n);
      long count = 0;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (!sigma.mod(p).isZero()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
