package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A206128
 * @author Gregory Morse
 */
public class A206128 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A206128() {
    super(3, Rule.CONSTANT_NONSINGULAR);
  }
}
