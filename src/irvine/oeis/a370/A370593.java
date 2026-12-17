package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370593 Number of integer partitions of n such that it is not possible to choose a different prime factor of each part.
 * @author Gregory Morse
 */
public class A370593 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370593() {
    super(true, 1, Mode.NONE);
  }
}
