package irvine.oeis.a325;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A325616 Triangle read by rows where T(n,k) is the number of length-k integer partitions of n into factorial numbers.
 * @author Gregory Morse
 */
public class A325616 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A325616() {
    super(0, false, (n, p) -> {
      long f = 1;
      int j = 1;
      for (int i = p.length - 1; i >= 0; --i) {
        while (f < p[i]) {
          f *= ++j;
        }
        if (f != p[i]) {
          return -1;
        }
      }
      return p.length;
    });
  }
}
