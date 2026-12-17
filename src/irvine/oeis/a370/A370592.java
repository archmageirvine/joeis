package irvine.oeis.a370;

import irvine.oeis.DivisorChoicePartitions;

/**
 * A370592 Number of integer partitions of n such that it is possible to choose a different prime factor of each part.
 * @author Gregory Morse
 */
public class A370592 extends DivisorChoicePartitions {

  /** Construct the sequence. */
  public A370592() {
    super(true, 1, Mode.ANY);
  }
}
