package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.CoupledArrayConvolution;

/**
 * A096584 Antidiagonal sums of the square array A096583, in which the n-th diagonal equals the convolution of the n-th row with the antidiagonal sums (this sequence).
 * @author Gregory Morse
 */
public class A096584 extends Sequence0 {
  private final CoupledArrayConvolution mTable = new CoupledArrayConvolution(true);
  private int mN = -1;

  @Override
  public Z next() {
    return mTable.antidiagonal(++mN);
  }
}
