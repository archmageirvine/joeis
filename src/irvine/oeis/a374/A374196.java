package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374196 a(n) is the minimum value of A017666 that it obtains among divisors of n larger than 1. By convention a(1) = 1.
 * @author Gregory Morse
 */
public class A374196 extends LambdaSequence {

  /** Construct the sequence. */
  public A374196() {
    super(1, n -> {
      Z min = Z.valueOf(n);
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne()) {
          min = min.min(d.divide(d.gcd(Functions.SIGMA1.z(d))));
        }
      }
      return min;
    });
  }
}
