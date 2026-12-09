package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.OrthogonalBinaryVectors;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A225987 T(n,k)=Number of pairs of orthogonal (-x,y) vectors of length k*(x+y), where x/y is the n-th rational &lt;= 1, ordered first by y and then x, e.g. 1/1, 1/2, 1/3, 2/3, 1/4, 3/4 ...
 * &lt;= 1, ordered first by y and then x, e.g. 1/1, 1/2, 1/3, 2/3, 1/4, 3/4 ...
 * @author Gregory Morse
 */
public class A225987 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A225987() {
    super(1);
  }

  private final OrthogonalBinaryVectors.ByRatio mRatios = new OrthogonalBinaryVectors.ByRatio();

  @Override
  public Z matrixElement(final int n, final int k) {
    return mRatios.count(n, k);
  }
}
