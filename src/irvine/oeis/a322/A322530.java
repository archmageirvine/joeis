package irvine.oeis.a322;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322530 Number of integer partitions of n with no 1's whose product of parts is a squarefree number.
 * @author Gregory Morse
 */
public class A322530 extends Sequence0 {

  private int mN = -1;

  private Z count(final int n, final int k, final Z product) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = k; j <= n; ++j) {
      if (Predicates.SQUARE_FREE.is(j) && product.gcd(Z.valueOf(j)).equals(Z.ONE)) {
        sum = sum.add(count(n - j, j + 1, product.multiply(j)));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 2, Z.ONE);
  }
}
