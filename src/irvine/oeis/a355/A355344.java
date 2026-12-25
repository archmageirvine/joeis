package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.gf.CatalanThetaCoefficients;
import irvine.oeis.triangle.Triangle;

/**
 * A355344 G.f.: A(x,y) = Sum_{n=-oo..+oo} (-1)^n * (x*y)^(n*(n+1)/2) * C(x)^n, where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108), as a triangle of coefficients T(n,k) of x^n*y^k in A(x,y), read by rows n &gt;= 0.
 * @author Gregory Morse
 */
public class A355344 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return CatalanThetaCoefficients.triangular(n, k, 1, 0, true);
  }
}
