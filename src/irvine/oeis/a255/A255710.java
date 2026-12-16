package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255710 Number of length n 1..(2+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255710 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255710() {
    super(Mode.ALPHABET, 4, Rule.NONPRIME, true);
  }
}
