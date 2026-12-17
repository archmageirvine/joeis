package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370807 Number of integer partitions of n into parts &gt; 1 such that it is not possible to choose a different prime factor of each part.
 * @author Gregory Morse
 */
public class A370807 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370807() {
    super(true, 2, Mode.NONE);
  }
}
