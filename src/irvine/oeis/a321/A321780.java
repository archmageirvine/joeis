package irvine.oeis.a321;

import irvine.oeis.partition.WilfSequence;

/**
 * A321780 Number of compositions of n into parts with distinct multiplicities and with exactly ten parts.
 * @author Gregory Morse
 */
public class A321780 extends WilfSequence {

  /** Construct the sequence. */
  public A321780() {
    super(10, 10, false, true);
  }
}
