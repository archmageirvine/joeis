package irvine.oeis.a212;

import irvine.oeis.partition.WilfSequence;

/**
 * A212116 Number of partitions of n into exactly 5 different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A212116 extends WilfSequence {

  /** Construct the sequence. */
  public A212116() {
    super(35, 5, true, false);
  }
}
