package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a120.A120903;
import irvine.oeis.triangle.CompletedTriangleView;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A117270 Matrix log of triangle M = A117269, which satisfies: M - (M-I)^2 = C where C is Pascal's triangle.
 * @author Gregory Morse
 */
public class A117270 extends CompletedTriangleView {

  protected A117270(final Sequence source) {
    super(Triangle.asTriangle(source));
  }

  /** Construct the sequence. */
  public A117270() {
    this(new A120903(-1));
  }

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.logarithmRow(mSource::get, n);
  }
}
