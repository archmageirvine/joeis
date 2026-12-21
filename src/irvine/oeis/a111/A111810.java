package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a098.A098539;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A111810 Matrix log of triangle A098539, which shifts columns left and up under matrix square; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111810 extends CompletedTriangleView {

  protected A111810(final Triangle source) {
    super(source);
  }

  /** Construct the sequence. */
  public A111810() {
    this(new A098539());
  }

  private Z scaled(final int n, final int k) {
    return mSource.get(n, k).multiply(Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(k)));
  }

  @Override
  protected Z[] computeRow(final int n) {
    // Conjugating by diag(n!) scales the logarithm by n!/k!. Divide out C(n,k).
    final Z[] row = UnitTriangularMatrix.logarithmRow(this::scaled, n);
    for (int k = 1; k < n; ++k) {
      row[k] = row[k].divide(Binomial.binomial(n, k));
    }
    return row;
  }
}
