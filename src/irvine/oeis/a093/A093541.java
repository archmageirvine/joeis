package irvine.oeis.a093;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;
import irvine.oeis.triangle.CoupledArrayConvolution;

/**
 * A093541 Square array, read by antidiagonals, where column (k+1) equals the self-convolution of row k, with row 0 and column 0 consisting of all 1's.
 * @author Gregory Morse
 */
public class A093541 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A093541() {
    super(0, new MemoryFunctionInt2<>() {
      private final CoupledArrayConvolution mTable = new CoupledArrayConvolution(false);

      @Override
      protected Z compute(final int n, final int k) {
        return mTable.element(k, n);
      }
    });
  }
}
