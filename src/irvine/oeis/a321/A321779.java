package irvine.oeis.a321;

import irvine.oeis.partition.WilfSequence;

/**
 * A321779 Number of compositions of n into parts with distinct multiplicities and with exactly nine parts.
 * @author Gregory Morse
 */
public class A321779 extends WilfSequence {

  /** Construct the sequence. */
  public A321779() {
    super(9, 9, false, true);
  }
}
