package irvine.oeis.a325;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A325433 Triangle T read by rows: T(n,k) is the number of partitions of n in which k is the least integer that is not a part and there are more parts &gt; k than there are &lt; k (n &gt;= k &gt; 0).
 * @author Gregory Morse
 */
public class A325433 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A325433() {
    super(1, false, (n, p) -> {
      int k = 1;
      int i = p.length - 1;
      while (i >= 0 && p[i] <= k) {
        if (p[i--] == k) {
          ++k;
        }
      }
      return i + 1 > p.length - i - 1 ? k : -1;
    });
  }
}
