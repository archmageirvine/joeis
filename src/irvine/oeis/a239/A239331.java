package irvine.oeis.a239;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A239331 Square array, read by antidiagonals: column k has g.f. (1+(k-1)*x)^2/(1-x)^3.
 * @author Gregory Morse
 */
public class A239331 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return Z.ONE.add(2L * n * k).add(Binomial.binomial(n, 2).multiply(Z.valueOf(k).square()));
  }
}
