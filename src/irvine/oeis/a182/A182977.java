package irvine.oeis.a182;

import irvine.oeis.ExtremalPartWeight;

/**
 * A182977 Total number of parts that are neither the smallest part nor the largest part in all partitions of n.
 * @author Gregory Morse
 */
public class A182977 extends ExtremalPartWeight {

  /** Construct the sequence. */
  public A182977() {
    super(0, Mode.INTERIOR, false, false, true, false);
  }
}
