package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370803 Number of integer partitions of n such that more than one set can be obtained by choosing a different divisor of each part.
 * @author Gregory Morse
 */
public class A370803 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370803() {
    super(false, 1, Mode.MULTIPLE);
  }
}
