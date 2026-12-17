package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370594 Number of integer partitions of n such that only one set can be obtained by choosing a different prime factor of each part.
 * @author Gregory Morse
 */
public class A370594 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370594() {
    super(true, 1, Mode.UNIQUE);
  }
}
