package irvine.oeis.a367;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A367106 Triangle read by rows where T(n,k) is the number of complete length-k integer partitions of n.
 * @author Gregory Morse
 */
public class A367106 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A367106() {
    super(0, false, (n, p) -> {
      int sum = 0;
      for (int i = p.length - 1; i >= 0; --i) {
        if (p[i] > sum + 1) {
          return -1;
        }
        sum += p[i];
      }
      return p.length;
    });
  }
}
