package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.gf.CoupledRowEgfs;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A145080 Square table, read by antidiagonals, where row e.g.f.s, R(n,x), satisfy: d/dx log( R(n,x) )/n = R(n+1,x) with R(n,0) = 1; that is, the logarithmic derivative of the e.g.f. of row n, divided by n, equals the e.g.f. of row n+1, for n&gt;=1.
 * @author Gregory Morse
 */
public class A145080 extends UpperLeftTriangle {
  private final CoupledRowEgfs mCoefficients = new CoupledRowEgfs();

  /** Construct the sequence. */
  public A145080() {
    super(0, 1, 0, 1);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    return i < 1 || j < 0 ? Z.ZERO : mCoefficients.get(false, i, j);
  }
}
