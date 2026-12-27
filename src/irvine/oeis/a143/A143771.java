package irvine.oeis.a143;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A143771 a(n) = gcd(k + n/k), where k is over all divisors of n.
 * @author Gregory Morse
 */
public class A143771 extends LambdaSequence {

  /** Construct the sequence. */
  public A143771() {
    super(1, n -> {
      Z g = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        g = g.gcd(d.add(Z.valueOf(n).divide(d)));
      }
      return g;
    });
  }
}
