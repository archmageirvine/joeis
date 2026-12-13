package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.math.zi.GaussianFactorization;
import irvine.math.zi.Zi;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A218855 Imaginary part of the arithmetic derivative for the triangle of Gaussian integers z = r + i*I, with r &gt;= 0 and i &gt;= 0.
 * @author Gregory Morse
 */
public class A218855 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A218855() {
    super(0, 0, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return GaussianFactorization.derivative(new Zi(n, k)).im();
  }
}
