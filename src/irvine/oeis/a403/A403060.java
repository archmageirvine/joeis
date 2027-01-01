package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403060 Sum of the numbers k in [1..n] such that n/gcd(n,k) is a square.
 * @author Gregory Morse
 */
public class A403060 extends LambdaSequence {

  /** Construct the sequence. */
  public A403060() {
    super(1, n -> {
      Z count = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.isSquare() && !d.isOne()) {
          count = count.add(Functions.PHI.z(d));
        }
      }
      return count.multiply(n).divide2().add(n);
    });
  }
}
