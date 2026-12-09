package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A227350 Product of lengths of runs of 0-bits in binary representation of n, or 1 if no nonleading zeros present.
 * @author Gregory Morse
 */
public class A227350 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A227350() {
    super(0, Z.ONE, A227350::zeroRunProduct);
  }

  private static Z zeroRunProduct(final int[] runs) {
    Z result = Z.ONE;
    for (int k = 1; k < runs.length; k += 2) {
      result = result.multiply(runs[k]);
    }
    return result;
  }
}
