package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.gf.CatalanThetaCoefficients;
import irvine.oeis.triangle.Triangle;

/**
 * A355346 G.f.: A(x,y) = Sum_{n=-oo..+oo} (x*y)^(n*(n+1)/2) * C(x)^(2*n-1), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A355346 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return CatalanThetaCoefficients.triangular(n, k, 2, -1, false);
  }
}
