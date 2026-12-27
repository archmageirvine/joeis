package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A095693 Triangle read by rows: T(n,k) is the number of multigraphs without loops on n labeled nodes with k edges and maximum degree 2.
 * @author Gregory Morse
 */
public class A095693 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final Z choose = Binomial.binomial(n - 1, j - 1);
      // A component containing the distinguished vertex is a path or a cycle.
      final Z paths = j == 1 ? Z.ONE : Functions.FACTORIAL.z(j).divide2();
      total = total.add(choose.multiply(paths).multiply(get(n - j, k - j + 1)));
      if (j >= 2) {
        final Z cycles = j == 2 ? Z.ONE : Functions.FACTORIAL.z(j - 1).divide2();
        total = total.add(choose.multiply(cycles).multiply(get(n - j, k - j)));
      }
    }
    return total;
  }
}
