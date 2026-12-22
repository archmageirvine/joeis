package irvine.oeis.a182;

import irvine.oeis.ExtremalPartWeight;

/**
 * A182978 Total number of parts that are the smallest part or the largest part in all partitions of n.
 * @author Gregory Morse
 */
public class A182978 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A182978() {
    super(1, Mode.EITHER, false, false, true, false);
  }
}
