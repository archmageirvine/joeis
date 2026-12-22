package irvine.oeis.a216;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.base.DigitLengthPowerCount;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A216653 Number A(n,k) of n-digit k-th powers; square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A216653 extends AntidiagonalSequence {

  private static MemoryFunctionInt2<Z> powers() {
    return new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return DigitLengthPowerCount.count(n, k);
      }
    };
  }

  /** Construct the sequence. */
  public A216653() {
    super(1, powers());
  }
}
