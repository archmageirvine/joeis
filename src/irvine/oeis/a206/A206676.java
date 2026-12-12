package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A206676
 * @author Gregory Morse
 */
public class A206676 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A206676() {
    super(3, Rule.HORIZONTAL_VERTICAL_DIFFERENT);
  }
}
