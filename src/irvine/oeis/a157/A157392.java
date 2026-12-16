package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157392 A partition product of Stirling_1 type [parameter k = 2] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157392 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157392() {
    super(1, 2, -1);
  }
}
