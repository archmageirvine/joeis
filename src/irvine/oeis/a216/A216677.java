package irvine.oeis.a216;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216677 Number of squares s^2 that divide the product of the divisors of n, such that rad(s) = rad(n), where rad(n) = A007947.
 * @author Gregory Morse
 */
public class A216677 extends LambdaSequence {

  /** Construct the sequence. */
  public A216677() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final long tau = fs.sigma0AsLong();
      Z res = Z.ONE;
      for (final Z p : fs.toZArray()) {
        res = res.multiply(tau * fs.getExponent(p) / 4);
      }
      return res;
    });
  }
}
