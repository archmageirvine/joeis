package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A245569 Numbers n such that binomial(2^n-1,n) is squarefree.
 * @author Gregory Morse
 */
public class A245569 extends Sequence1 {

  private int mN = -1;

  private boolean accept(final int n) {
    final Z power = Z.ONE.shiftLeft(n);
    Z den = Functions.FACTORIAL.z(n);
    Z product = Z.ONE;
    // Cancel n! before testing the individual factors and their coprimality.
    for (int k = 1; k <= n; ++k) {
      final Z t = power.subtract(k);
      final Z g = t.gcd(den);
      den = den.divide(g);
      final Z u = t.divide(g);
      if (!product.gcd(u).isOne() || !Predicates.SQUARE_FREE.is(u)) {
        return false;
      }
      product = product.multiply(u);
    }
    return true;
  }

  @Override
  public Z next() {
    while (!accept(++mN)) {
      // Continue searching.
    }
    return Z.valueOf(mN);
  }
}
