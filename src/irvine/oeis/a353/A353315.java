package irvine.oeis.a353;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A353315 Triangle read by rows where T(n,k) is the number of integer partitions of n with k parts on or below the diagonal (weak non-excedances).
 * @author Gregory Morse
 */
public class A353315 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A353315() {
    super(0, false, (n, p) -> {
      int k = 0;
      while (k < p.length && p[k] > k + 1) {
        ++k;
      }
      return p.length - k;
    });
  }
}
