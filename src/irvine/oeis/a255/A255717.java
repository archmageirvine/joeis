package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255717 Number of length 2 1..(n+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255717 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255717() {
    super(Mode.LENGTH, 2, Rule.NONPRIME, true);
  }
}
