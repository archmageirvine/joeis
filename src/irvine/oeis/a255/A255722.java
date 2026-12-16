package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255722 Number of length 7 1..(n+2) arrays with no leading partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A255722 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255722() {
    super(Mode.LENGTH, 7, Rule.NONPRIME, true);
  }
}
