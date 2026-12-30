package irvine.oeis.a246;

import irvine.oeis.partition.WilfSequence;

/**
 * A246234 Number of compositions of n into exactly seven different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A246234 extends WilfSequence {

  /** Construct the sequence. */
  public A246234() {
    super(84, 7, true, true);
  }
}
