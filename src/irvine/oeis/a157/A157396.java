package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157396 A partition product of Stirling_2 type [parameter k = -6] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157396 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157396() {
    super(1, -6, -5);
  }
}
