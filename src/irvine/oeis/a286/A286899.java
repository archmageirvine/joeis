package irvine.oeis.a286;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A286899 Array read by antidiagonals: A(n, L) is the number of closed walks of length 2L along the edges of an n-cube based at a vertex, for n &gt;= 1 and L &gt;= 1.
 * @author Gregory Morse
 */
public class A286899 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A286899() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      sum = sum.add(Binomial.binomial(n, j).multiply(Z.valueOf(n - 2L * j).pow(2L * k)));
    }
    return sum.shiftRight(n);
  }
}
