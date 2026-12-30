package irvine.oeis.a212;

import irvine.oeis.partition.WilfSequence;

/**
 * A212117 Number of partitions of n into exactly 6 different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A212117 extends WilfSequence {

  /** Construct the sequence. */
  public A212117() {
    super(56, 6, true, false);
  }
}
