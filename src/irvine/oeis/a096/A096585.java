package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.CoupledArrayConvolution;

/**
 * A096585 Main diagonal of the square array A096583, in which the n-th diagonal equals the convolution of the n-th row with the antidiagonal sums (A096584).
 * @author Gregory Morse
 */
public class A096585 extends Sequence0 {
  private final CoupledArrayConvolution mTable = new CoupledArrayConvolution(true);
  private int mN = -1;

  @Override
  public Z next() {
    return mTable.element(++mN, mN);
  }
}
