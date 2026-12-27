package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.LambdaArray;

/**
 * A185282 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals: A(n,k) is the number of n-element subsets that can be chosen from {1,2,...,2*n^k} having element sum n^(k+1).
 * @author Gregory Morse
 */
public class A185282 extends LambdaArray {

  /** Construct the sequence. */
  public A185282() {
    super(0, A185282::count);
  }

  private static Z count(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Subtract 1, ..., n from the sorted subset to get a partition in a rectangle.
    final int m = Z.valueOf(n).pow(k).intValueExact();
    final int e = Math.toIntExact(n * (long) m - n * (n + 1L) / 2);
    return new GaussianBinomialPolynomials().slice(Math.multiplyExact(2, m), n, e);
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : count(Math.toIntExact(n), Math.toIntExact(k));
  }
}
