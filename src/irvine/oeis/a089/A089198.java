package irvine.oeis.a089;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A089198 Triangle read by rows: T(n,k) (n&gt;=0, 0&lt;=k&lt;=n) = number of non-squashing partitions of n into distinct parts of which the greatest is k.
 * @author Gregory Morse
 */
public class A089198 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A089198() {
    super(0, true, (n, p) -> {
      int sum = 0;
      for (int i = p.length - 1; i >= 0; --i) {
        if (p[i] < sum) {
          return -1;
        }
        sum += p[i];
      }
      return p[0];
    });
  }
}
