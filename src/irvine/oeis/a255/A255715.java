package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255715 Number of length n 1..(7+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255715 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255715() {
    super(Mode.ALPHABET, 9, Rule.NONPRIME, true);
  }
}
