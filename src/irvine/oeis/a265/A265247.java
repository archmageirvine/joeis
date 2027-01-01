package irvine.oeis.a265;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A265247 Triangle read by rows: T(n,k) is the number of partitions of n in which the 2nd smallest part is k when the partition has at least 2 distinct parts and 0 otherwise; (n&gt;=1, 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A265247 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A265247() {
    super(1, false, (n, p) -> {
      for (int i = p.length - 2; i >= 0; --i) {
        if (p[i] != p[i + 1]) {
          return p[i] + 1;
        }
      }
      return 1;
    });
  }
}
