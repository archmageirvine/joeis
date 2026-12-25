package irvine.oeis.a240;

import irvine.oeis.triangle.DistinctParityArray;

/**
 * A240021 Number T(n,k) of partitions of n into distinct parts, where k is the difference between the number of odd parts and the number of even parts; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A240021 extends DistinctParityArray {

  /** Construct the sequence. */
  public A240021() {
    super(Statistic.DIFFERENCE);
  }
}
