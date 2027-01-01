package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322529 Number of integer partitions of n whose parts all have the same number of prime factors (counted with or without multiplicity) and whose product of parts is a squarefree number.
 * @author Gregory Morse
 */
public class A322529 extends Sequence0 {

  private int mN = -1;

  private Z count(final int n, final int min, final int omega, final Z product) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = min; k <= n; ++k) {
      if ((k == n || k < n - k) && Predicates.SQUARE_FREE.is(k) && product.gcd(Z.valueOf(k)).isOne()) {
        final int w = Functions.OMEGA.i(k);
        if (omega == 0 || omega == w) {
          sum = sum.add(count(n - k, k + 1, w, product.multiply(k)));
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    // All ones, or distinct pairwise coprime squarefree parts greater than one.
    return ++mN == 0 ? Z.ONE : count(mN, 2, 0, Z.ONE).add(1);
  }
}
