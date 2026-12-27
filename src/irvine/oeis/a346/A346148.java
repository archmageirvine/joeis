package irvine.oeis.a346;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A346148 Square array read by descending antidiagonals: T(n, k) = mu^n(k) where mu^1(k) = mu(k) = A008683(k) and for each n &gt;= 1, mu^(n+1)(k) is the Dirichlet convolution of mu(k) and mu^n(k).
 * @author Gregory Morse
 */
public class A346148 extends LambdaTable {

  private static Z coefficient(final int power, final int n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      result = result.multiply(Binomial.binomial(power, e));
      if ((e & 1) != 0) {
        result = result.negate();
      }
    }
    return result;
  }

  /** Construct the sequence. */
  public A346148() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> coefficient(k, n + 1 - k));
  }
}
