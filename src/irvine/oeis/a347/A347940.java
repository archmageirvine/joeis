package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A347940 Array T(n, k) = Sum_{j=2..n+2} (-1)^(n-j)*Stirling2(n+1, j-1)*j!*j^k/2, for n and k &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A347940 extends LambdaArray {

  /** Construct the sequence. */
  public A347940() {
    super(0, A347940::entry);
  }

  private static Z entry(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 2; j <= n + 2; ++j) {
      final Z term = Functions.STIRLING2.z(n + 1, j - 1).multiply(Functions.FACTORIAL.z(j)).multiply(Z.valueOf(j).pow(k));
      sum = sum.signedAdd(((n - j) & 1) == 0, term);
    }
    return sum.divide2();
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : entry(Math.toIntExact(n), Math.toIntExact(k));
  }
}
