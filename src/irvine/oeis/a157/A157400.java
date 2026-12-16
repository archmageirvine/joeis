package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157400 A partition product with biggest-part statistic of Stirling_1 type (with parameter k = -2) as well as of Stirling_2 type (with parameter k = -2), (triangle read by rows).
 * @author Gregory Morse
 */
public class A157400 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157400() {
    super(1, -2, -1);
  }
}
