package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255713 Number of length n 1..(5+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255713 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255713() {
    super(Mode.ALPHABET, 7, Rule.NONPRIME, true);
  }
}
