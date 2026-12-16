package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255714 Number of length n 1..(6+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255714 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255714() {
    super(Mode.ALPHABET, 8, Rule.NONPRIME, true);
  }
}
