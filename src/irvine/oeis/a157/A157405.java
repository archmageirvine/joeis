package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157405 A partition product of Stirling_2 type [parameter k = 5] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157405 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157405() {
    super(0, 5, 6);
  }
}
