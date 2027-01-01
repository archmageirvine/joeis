package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.a354.A354794;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.Triangle;

/**
 * A360657 Number triangle T associated with 2-Stirling numbers and Lehmer-Comtet numbers (see Comments and Formula section).
 * @author Gregory Morse
 */
public class A360657 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A360657() {
    super(Triangle.asTriangle(new A354794()));
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      row[k] = mSource.get(n, k).add(row[k + 1].multiply(k));
    }
    return row;
  }
}
