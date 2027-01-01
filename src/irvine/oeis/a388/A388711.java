package irvine.oeis.a388;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A388711 Triangle read by rows where T(n,k) is the number of integer partitions of n into k parts with choosable initial intervals.
 * @author Gregory Morse
 */
public class A388711 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A388711() {
    super(0, false, (n, p) -> {
      for (int i = 0; i < p.length; ++i) {
        if (p[i] < p.length - i) {
          return -1;
        }
      }
      return p.length;
    });
  }
}
