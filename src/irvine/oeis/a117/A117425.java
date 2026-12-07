package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;

/**
 * A117425 Triangle T, read by rows, formed by a column bisection of triangle A117418: column k of T equals column 2*k of A117418.
 * @author Gregory Morse
 */
public class A117425 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A117425() {
    super(new A117418());
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = mSource.get(n, 0);
    for (int k = 1; k <= n; ++k) {
      Z sum = Z.ZERO;
      for (int j = k; j <= n; ++j) {
        sum = sum.add(mSource.get(n, j).multiply(mSource.get(j - 1, k - 1)));
      }
      row[k] = sum;
    }
    return row;
  }
}
