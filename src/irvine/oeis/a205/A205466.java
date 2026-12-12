package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205466
 * @author Gregory Morse
 */
public class A205466 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205466() {
    super(4, Rule.NEIGHBOR_DIFFERENT);
  }
}
