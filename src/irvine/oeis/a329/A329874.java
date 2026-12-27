package irvine.oeis.a329;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A329874 Array read by antidiagonals: A(n,k) = number of digraphs on n unlabeled nodes, arbitrarily colored with k given colors (n &gt;= 1, k &gt;= 1).
 * @author Gregory Morse
 */
public class A329874 extends BaseTriangle {

  private final A329546 mExact = new A329546();

  /** Construct the sequence. */
  public A329874() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int colors = n + 1 - k;
    Z sum = Z.ZERO;
    for (int j = 1; j <= Math.min(k, colors); ++j) {
      sum = sum.add(Binomial.binomial(colors, j).multiply(mExact.triangleElement(k, j)));
    }
    return sum;
  }
}
