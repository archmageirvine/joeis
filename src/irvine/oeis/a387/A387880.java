package irvine.oeis.a387;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A387880 Triangle read by rows where T(n,k) is the number of subdiagonal multisets summing to n (or reversed partitions of n) with maximum k.
 * @author Gregory Morse
 */
public class A387880 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A387880() {
    super(0, false, (n, p) -> {
      for (int i = 0; i < p.length; ++i) {
        if (p[i] > p.length - i) {
          return -1;
        }
      }
      return p[0];
    });
  }
}
