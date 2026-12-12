package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205520
 * @author Gregory Morse
 */
public class A205520 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205520() {
    super(3, Rule.NEIGHBOR_DIFFERENT);
  }
}
