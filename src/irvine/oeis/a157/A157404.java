package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157404 A partition product of Stirling_2 type [parameter k = 4] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157404 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157404() {
    super(1, 4, 5);
  }
}
