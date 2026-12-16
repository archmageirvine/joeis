package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255721 Number of length 6 1..(n+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255721 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255721() {
    super(Mode.LENGTH, 6, Rule.NONPRIME, true);
  }
}
