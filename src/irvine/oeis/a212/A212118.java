package irvine.oeis.a212;

import irvine.oeis.partition.WilfSequence;

/**
 * A212118 Number of partitions of n into exactly 7 different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A212118 extends WilfSequence {

  /** Construct the sequence. */
  public A212118() {
    super(84, 7, true, false);
  }
}
