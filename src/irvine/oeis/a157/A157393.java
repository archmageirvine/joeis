package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;

/**
 * A157393 A partition product of Stirling_1 type [parameter k = 3] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157393 extends LargestBlockPartitionTriangle {

  /** Construct the sequence. */
  public A157393() {
    super(1, 3, -1);
  }
}
