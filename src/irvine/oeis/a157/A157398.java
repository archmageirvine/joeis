package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157398 A partition product of Stirling_2 type [parameter k = -4] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157398 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157398() {
    super(1, -4, -3);
  }
}
