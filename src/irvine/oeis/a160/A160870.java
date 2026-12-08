package irvine.oeis.a160;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A160870 Array read by antidiagonals: T(n,k) is the number of sublattices of index n in generic k-dimensional lattice (n &gt;= 1, k &gt;= 1).
 * @author Gregory Morse
 */
public class A160870 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A160870() {
    super(1, 1, 1, 1);
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final FactorSequence fs = Jaguar.factor(n);
    Z count = Z.ONE;
    for (final Z p : fs.toZArray()) {
      Z up = p.pow(k);
      Z down = p;
      Z gaussian = Z.ONE;
      // The local factor is the Gaussian coefficient [k+e-1, e]_p.
      for (int j = 0; j < fs.getExponent(p); ++j) {
        gaussian = gaussian.multiply(up.subtract(1)).divide(down.subtract(1));
        up = up.multiply(p);
        down = down.multiply(p);
      }
      count = count.multiply(gaussian);
    }
    return count;
  }
}
