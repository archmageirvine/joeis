package irvine.oeis.a212;

import irvine.oeis.partition.WilfSequence;

/**
 * A212115 Number of partitions of n into exactly 4 different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A212115 extends WilfSequence {

  /** Construct the sequence. */
  public A212115() {
    super(20, 4, true, false);
  }
}
