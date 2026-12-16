package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255719 Number of length 4 1..(n+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255719 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255719() {
    super(Mode.LENGTH, 4, Rule.NONPRIME, true);
  }
}
