package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255712 Number of length n 1..(4+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255712 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255712() {
    super(Mode.ALPHABET, 6, Rule.NONPRIME, true);
  }
}
