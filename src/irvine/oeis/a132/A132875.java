package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A132875 Triangle T, read by rows, where g.f. of row n of T^n = (y + n*(n+1))^n for n&gt;=0 and T^n denotes the n-th matrix power of T.
 * @author Gregory Morse
 */
public class A132875 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.solvePowerRow(this::get, UnitTriangularMatrix.binomialRow(n, (long) n * (n + 1)), n);
  }

  /** Construct the sequence. */
  public A132875() {
    super();
  }
}
