package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254220 Number of length 3 1..(n+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254220 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254220() {
    super(Mode.LENGTH, 3, Rule.BOTH, true);
  }
}
