package irvine.oeis.a116;

import irvine.oeis.triangle.DistinctParityArray;

/**
 * A116674 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts and having exactly k distinct parts (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116674 extends DistinctParityArray {

  /** Construct the sequence. */
  public A116674() {
    super(Statistic.ODD_SIZES);
  }
}
