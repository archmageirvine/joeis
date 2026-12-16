package irvine.oeis.a157;

import irvine.oeis.LargestBlockPartitionTriangle;
import irvine.oeis.PrependSequence;

/**
 * A157401 A partition product of Stirling_2 type [parameter k = 1] with biggest-part statistic (triangle read by rows).
 * @author Gregory Morse
 */
public class A157401 extends PrependSequence {

  /** Construct the sequence. */
  public A157401() {
    super(1, new LargestBlockPartitionTriangle(1, 1, 2), 1);
  }
}
