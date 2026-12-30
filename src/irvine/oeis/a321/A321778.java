package irvine.oeis.a321;

import irvine.oeis.partition.WilfSequence;

/**
 * A321778 Number of compositions of n into parts with distinct multiplicities and with exactly eight parts.
 * @author Gregory Morse
 */
public class A321778 extends WilfSequence {

  /** Construct the sequence. */
  public A321778() {
    super(8, 8, false, true);
  }
}
