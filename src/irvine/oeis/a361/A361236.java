package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A361236 Array read by antidiagonals: T(n,k) is the number of noncrossing k-gonal cacti with n polygons up to rotation.
 * @author Gregory Morse
 */
public class A361236 extends LambdaTable {

  static Z fuss(final long n, final long k, final long r) {
    final long m = n * (2 * k - 1) + r;
    return Binomial.binomial(m, n).multiply(r).divide(m);
  }

  static Z rotations(final long n, final long k) {
    if (n == 0) {
      return Z.ONE;
    }
    final long g = Functions.GCD.l(n - 1, k);
    Z sum = Z.ZERO;
    for (long d = 2; d <= g; ++d) {
      if (g % d == 0) {
        sum = sum.add(fuss((n - 1) / d, k, 2 * k / d).multiply(Functions.PHI.z(d)));
      }
    }
    final long size = (k - 1) * n + 1;
    return fuss(n, k, 1).multiply(k).add(sum.multiply(size)).divide(size * k);
  }

  /** Construct the sequence. */
  public A361236() {
    super(0, 0, n -> new Integer[] {0, n}, (n, j) -> rotations(j, n - j + 1));
  }
}
