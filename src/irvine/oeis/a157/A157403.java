package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157403 A partition product of Stirling_2 type [parameter k = 3] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157403 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157403() {
    super(1, 3, 4);
  }
}
