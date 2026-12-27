package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A136220 Triangle P, read by rows, where column k of P^3 equals column 0 of P^(3k+3) such that column 0 of P^3 equals column 0 of P shift one row up, with P(0,0)=1.
 * @author Gregory Morse
 */
public class A136220 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A136220() {
    super(new A136231());
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = mSource.get(n, k);
    }
    return UnitTriangularMatrix.solvePowerRow(this::get, row, 3);
  }
}
