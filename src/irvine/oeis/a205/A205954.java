package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205954
 * @author Gregory Morse
 */
public class A205954 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205954() {
    super(4, Rule.HORIZONTAL_VERTICAL_DIFFERENT);
  }
}
