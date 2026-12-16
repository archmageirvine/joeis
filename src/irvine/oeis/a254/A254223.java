package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254223 Number of length 6 1..(n+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254223 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254223() {
    super(Mode.LENGTH, 6, Rule.BOTH, true);
  }
}
