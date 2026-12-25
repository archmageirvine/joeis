package irvine.oeis.a096;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.CoupledArrayConvolution;

/**
 * A096583 Symmetric square array T(n,k)=T(k,n), read by antidiagonals, such that the n-th diagonal equals the convolution of the n-th row with the antidiagonal sums, with T(0,n)=1, for n&gt;=0.
 * @author Gregory Morse
 */
public class A096583 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A096583() {
    super(0, new MemoryFunctionInt2<>() {
      private final CoupledArrayConvolution mTable = new CoupledArrayConvolution(true);

      @Override
      protected Z compute(final int n, final int k) {
        return mTable.element(k, n);
      }
    });
  }
}
