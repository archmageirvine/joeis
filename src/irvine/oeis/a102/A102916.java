package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;

/**
 * A102916 Triangle, read by rows, where the antidiagonals are formed by interleaving the rows of triangle A102098 with the rows of its matrix square (A102920).
 * @author Gregory Morse
 */
public class A102916 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A102916() {
    super(new A102098());
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      final int r = (n + k) / 2;
      if (((n - k) & 1) == 0) {
        row[k] = mSource.get(r, k);
      } else {
        Z sum = Z.ZERO;
        for (int j = k; j <= r; ++j) {
          sum = sum.add(mSource.get(r, j).multiply(mSource.get(j, k)));
        }
        row[k] = sum;
      }
    }
    return row;
  }
}
