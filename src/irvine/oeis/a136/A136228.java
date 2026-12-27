package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A136228 Triangle U, read by rows, where column k of U^(j+1) = column j of P^(3k+1) for j&gt;=0, k&gt;=0 and P=A136220.
 * @author Gregory Morse
 */
public class A136228 extends CompletedTriangleView {

  private final int mResidue;

  protected A136228(final int residue) {
    super(new A136220());
    mResidue = residue;
  }

  /** Construct the sequence. */
  public A136228() {
    this(1);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = UnitTriangularMatrix.powerRow(mSource::get, n - k, 3L * k + mResidue)[0];
    }
    return row;
  }
}
