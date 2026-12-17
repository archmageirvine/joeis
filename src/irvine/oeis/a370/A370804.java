package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370804 Number of non-condensed integer partitions of n into parts &gt; 1.
 * @author Gregory Morse
 */
public class A370804 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370804() {
    super(false, 2, Mode.NONE);
  }
}
