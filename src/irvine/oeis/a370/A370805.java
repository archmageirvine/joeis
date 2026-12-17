package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370805 Number of condensed integer partitions of n into parts &gt; 1.
 * @author Gregory Morse
 */
public class A370805 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370805() {
    super(false, 2, Mode.ANY);
  }
}
