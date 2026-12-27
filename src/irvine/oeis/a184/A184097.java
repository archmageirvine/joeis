package irvine.oeis.a184;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A184097 T(n,k)=Half the number of nXk toroidal binary arrays with each element having the sum of its vertical neighbors equal to the sum of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A184097 extends LambdaArray {

  // A torus Fourier mode is allowed precisely when its two roots of
  // unity are equal or reciprocal. Thus a(i,j) = u(i+j) + v(i-j)
  // modulo d = gcd(rows, columns). For even d the two parities are
  // independent. Within each component every pair occurs, so normalize
  // min(u) = 0 and count according to max(u) = t.
  static Z count(final int alphabet, final long d) {
    final long r = (d & 1) == 0 ? d / 2 : d;
    Z sum = Z.valueOf(alphabet).pow(r);
    for (int t = 1; t < alphabet; ++t) {
      final Z ways = Z.valueOf(t + 1).pow(r).subtract(Z.valueOf(t).pow(r).multiply2()).add(Z.valueOf(t - 1).pow(r));
      sum = sum.add(ways.multiply(Z.valueOf(alphabet - t).pow(r)));
    }
    return r == d ? sum : sum.square();
  }

  protected A184097(final int alphabet, final int divisor) {
    super(1, 1, 1, -1, (n, k) -> count(alphabet, Functions.GCD.l(n, k)).divide(divisor));
  }

  /** Construct the sequence. */
  public A184097() {
    this(2, 2);
  }
}
