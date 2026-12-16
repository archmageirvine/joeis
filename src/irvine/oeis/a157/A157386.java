package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157386 A partition product of Stirling_1 type [parameter k = -6] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157386 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157386() {
    super(1, -6, -1);
  }
}
