package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A284569 a(n) = LCM of the lengths of runs of 1-bits in binary representation of n.
 * @author Gregory Morse
 */
public class A284569 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A284569() {
    super(0, Z.ONE, A284569::oneRunLcm);
  }

  private static Z oneRunLcm(final int[] runs) {
    Z result = Z.ONE;
    for (int k = 0; k < runs.length; k += 2) {
      result = result.lcm(runs[k]);
    }
    return result;
  }
}
