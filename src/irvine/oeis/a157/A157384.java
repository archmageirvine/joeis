package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157384 A partition product of Stirling_1 type [parameter k = -4] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157384 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157384() {
    super(1, -4, -1);
  }
}
