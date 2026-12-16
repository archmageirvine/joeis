package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157402 A partition product of Stirling_2 type [parameter k = 2] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157402 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157402() {
    super(1, 2, 3);
  }
}
