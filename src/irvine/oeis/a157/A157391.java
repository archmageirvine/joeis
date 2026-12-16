package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157391 A partition product of Stirling_1 type [parameter k = 1] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157391 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157391() {
    super(1, 1, -1);
  }
}
