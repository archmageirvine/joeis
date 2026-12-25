package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A361652 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = n! * Sum_{j=0..floor(n/2)} k^j * Stirling2(n-j,j)/(n-j)!.
 * @author Gregory Morse
 */
public class A361652 extends LambdaArray {

  /** Construct the sequence. */
  public A361652() {
    super(0, A361652::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    final Z f = Functions.FACTORIAL.z(n);
    for (int j = 0; j <= n / 2; ++j) {
      final Z term = f.divide(Functions.FACTORIAL.z(n - j)).multiply(Functions.STIRLING2.z(n - j, j).abs()).multiply(Z.valueOf(k).pow(j));
      sum = sum.add(term);
    }
    return sum;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : entry(Math.toIntExact(n), Math.toIntExact(k));
  }
}
