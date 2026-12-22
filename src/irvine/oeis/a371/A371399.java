package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371399 a(n) = 2^n * Sum_{k=0..n} binomial(k + n, k) * binomial(2*n - k, n) * (-1/2)^k.
 * @author Gregory Morse
 */
public class A371399 extends LambdaSequence {

  /** Construct the sequence. */
  public A371399() {
    super(0, n -> {
      final Q value = new Q(Z.ONE.shiftLeft(n)).multiply(Rationals.SINGLETON.sum(0, n,
        k -> new Q(Functions.BINOMIAL.z(Z.valueOf(k).add(n), Z.valueOf(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(k), Z.valueOf(n))))
        .multiply(new Q(-1, 2).pow(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
