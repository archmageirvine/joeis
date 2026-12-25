package irvine.oeis.a116;

import irvine.oeis.triangle.DistinctParityArray;

/**
 * A116675 Triangle read by rows: T(n,k) is the number of partitions of n into distinct part and having exactly k odd parts (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A116675 extends DistinctParityArray {

  /** Construct the sequence. */
  public A116675() {
    super(Statistic.ODD_COUNT);
  }
}
