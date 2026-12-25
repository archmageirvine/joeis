package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.CoupledArrayConvolution;

/**
 * A093542 Antidiagonal sums of square array A093541, in which column (k+1) equals the self-convolution of row k.
 * @author Gregory Morse
 */
public class A093542 extends Sequence0 {
  private final CoupledArrayConvolution mTable = new CoupledArrayConvolution(false);
  private int mN = -1;

  @Override
  public Z next() {
    return mTable.antidiagonal(++mN);
  }
}
