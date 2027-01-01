package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A331385 Irregular triangle read by rows where T(n,k) is the number of integer partitions y of n such that Sum_i prime(y_i) = n + k.
 * @author Gregory Morse
 */
public class A331385 extends PartitionStatisticTriangle {

  /**
   * Construct the sequence.
   * @param shift subtract the sum of the parts
   */
  protected A331385(final boolean shift) {
    super(0, 0, 0, 1, 1, 0, A331385::bound, true, (i, m) -> m * (Functions.PRIME.i(i) - (shift ? i : 0)));
  }

  /** Construct the sequence. */
  public A331385() {
    this(true);
  }

  private static int bound(final int n) {
    int max = 0;
    for (int i = 1; i <= n; ++i) {
      max = Math.max(max, (Functions.PRIME.i(i) - 1) / i + 1);
    }
    return Math.multiplyExact(n, max);
  }
}
