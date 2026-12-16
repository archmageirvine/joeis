package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157397 A partition product of Stirling_2 type [parameter k = -5] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157397 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157397() {
    super(1, -5, -4);
  }
}
