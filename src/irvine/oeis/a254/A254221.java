package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254221 Number of length 4 1..(n+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254221 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254221() {
    super(Mode.LENGTH, 4, Rule.BOTH, true);
  }
}
