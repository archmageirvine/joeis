package irvine.oeis.a116;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A116199 a(n) = the number of positive divisors of n which are coprime to sigma(n) = A000203(n).
 * @author Gregory Morse
 */
public class A116199 extends LambdaSequence {

  protected A116199(final Function1 f) {
    super(1, n -> {
      final Z value = f.z(n);
      Z m = Z.valueOf(n);
      // Remove the full prime powers of n supported on f(n).
      for (Z g = m.gcd(value); !Z.ONE.equals(g); g = m.gcd(value)) {
        m = m.divide(g);
      }
      return Functions.SIGMA0.z(m);
    });
  }

  /** Construct the sequence. */
  public A116199() {
    this(Functions.SIGMA1);
  }
}
