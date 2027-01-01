package irvine.oeis.a401;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401707 The largest unitary divisor d of n with gcd(d, sigma(d)) = 1.
 * @author Gregory Morse
 */
public class A401707 extends LambdaSequence {

  /** Construct the sequence. */
  public A401707() {
    super(1, n -> {
      Z max = Z.ONE;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        if (d.compareTo(max) > 0 && d.gcd(Functions.SIGMA1.z(d)).equals(Z.ONE)) {
          max = d;
        }
      }
      return max;
    });
  }
}
