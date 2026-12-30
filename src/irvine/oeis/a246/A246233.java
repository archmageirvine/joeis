package irvine.oeis.a246;

import irvine.oeis.partition.WilfSequence;

/**
 * A246233 Number of compositions of n into exactly six different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A246233 extends WilfSequence {

  /** Construct the sequence. */
  public A246233() {
    super(56, 6, true, true);
  }
}
