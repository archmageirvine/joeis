package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254219 Number of length 2 1..(n+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254219 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254219() {
    super(Mode.LENGTH, 2, Rule.BOTH, true);
  }
}
