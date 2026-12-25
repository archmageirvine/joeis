package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A362837 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = (-1)^n * n! * Sum_{j=0..floor(n/2)} k^(n-j) * Stirling1(n-j,j)/(n-j)!.
 * @author Gregory Morse
 */
public class A362837 extends LambdaArray {

  /** Construct the sequence. */
  public A362837() {
    super(0, A362837::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    final Z f = Functions.FACTORIAL.z(n);
    for (int j = 0; j <= n / 2; ++j) {
      final Z term = f.divide(Functions.FACTORIAL.z(n - j)).multiply(Functions.STIRLING1.z(n - j, j).abs()).multiply(Z.valueOf(k).pow(n - j));
      sum = sum.add(term);
    }
    return sum;
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : entry(Math.toIntExact(n), Math.toIntExact(k));
  }
}
