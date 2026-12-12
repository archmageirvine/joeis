package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A206512
 * @author Gregory Morse
 */
public class A206512 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A206512() {
    super(3, Rule.MONOTONE);
  }
}
