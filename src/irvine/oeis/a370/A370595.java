package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370595 Number of integer partitions of n such that only one set can be obtained by choosing a different divisor of each part.
 * @author Gregory Morse
 */
public class A370595 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370595() {
    super(false, 1, Mode.UNIQUE);
  }
}
