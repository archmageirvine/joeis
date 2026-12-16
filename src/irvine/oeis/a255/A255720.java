package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255720 Number of length 5 1..(n+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255720 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255720() {
    super(Mode.LENGTH, 5, Rule.NONPRIME, true);
  }
}
