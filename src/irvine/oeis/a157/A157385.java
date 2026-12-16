package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157385 A partition product of Stirling_1 type [parameter k = -5] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157385 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157385() {
    super(1, -5, -1);
  }
}
