package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.CoupledArrayConvolution;

/**
 * A093543 Main diagonal of square array A093541, in which column (k+1) equals the self-convolution of row k.
 * @author Gregory Morse
 */
public class A093543 extends Sequence0 {
  private final CoupledArrayConvolution mTable = new CoupledArrayConvolution(false);
  private int mN = -1;

  @Override
  public Z next() {
    return mTable.element(++mN, mN);
  }
}
