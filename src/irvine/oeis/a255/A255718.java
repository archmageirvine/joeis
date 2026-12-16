package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255718 Number of length 3 1..(n+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255718 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255718() {
    super(Mode.LENGTH, 3, Rule.NONPRIME, true);
  }
}
