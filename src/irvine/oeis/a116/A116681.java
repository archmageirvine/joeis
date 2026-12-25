package irvine.oeis.a116;

import irvine.oeis.triangle.DistinctParityArray;

/**
 * A116681 Triangle read by rows: T(n,k) is the number of partitions of n into distinct parts, in which the sum of the odd parts is k (n&gt;=0, 0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A116681 extends DistinctParityArray {

  /** Construct the sequence. */
  public A116681() {
    super(Statistic.ODD_SUM);
  }
}
