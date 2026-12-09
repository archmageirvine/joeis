package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A333768 Minimum part of the n-th composition in standard order. a(0) = 0.
 * @author Gregory Morse
 */
public class A333768 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A333768() {
    super(0, Z.ZERO, A333768::minimumPart);
  }

  private static Z minimumPart(final int[] runs) {
    if ((runs.length & 1) == 1) {
      return Z.ONE;
    }
    for (int k = 0; k < runs.length; k += 2) {
      if (runs[k] > 1) {
        return Z.ONE;
      }
    }
    return Z.valueOf(shortest(runs, 0) + 1L);
  }
}
