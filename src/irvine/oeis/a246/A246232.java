package irvine.oeis.a246;

import irvine.oeis.partition.WilfSequence;

/**
 * A246232 Number of compositions of n into exactly five different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A246232 extends WilfSequence {

  /** Construct the sequence. */
  public A246232() {
    super(35, 5, true, true);
  }
}
