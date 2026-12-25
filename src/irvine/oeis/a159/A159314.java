package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.gf.CoupledRowEgfs;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A159314 Rectangular array, read by antidiagonals, where row e.g.f.s, R(n,x), satisfy: d/dx log( R(n,x) ) = R(n+1,x)^(2^n) with R(n,0) = 1; that is, the logarithmic derivative of the e.g.f. of row n equals the e.g.f. of row n+1 to the 2^n power, for n&gt;=0.
 * @author Gregory Morse
 */
public class A159314 extends UpperLeftTriangle {
  private final CoupledRowEgfs mCoefficients = new CoupledRowEgfs();

  /** Construct the sequence. */
  public A159314() {
    super(0, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    return i < 0 || j < 0 ? Z.ZERO : mCoefficients.binary(i, j);
  }
}
