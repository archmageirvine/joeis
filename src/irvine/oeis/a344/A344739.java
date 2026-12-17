package irvine.oeis.a344;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A344739 Triangle read by rows where T(n,k) is the number of strict integer partitions of n with reverse-alternating sum k, with k ranging from -n to n in steps of 2.
 * @author Gregory Morse
 */
public class A344739 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A344739() {
    super(0, true, (n, p) -> {
      int sum = 0;
      for (int j = p.length - 1; j >= 0; j -= 2) {
        sum += p[j];
      }
      return sum;
    });
  }
}
