package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254214 Number of length n 1..(4+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254214 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254214() {
    super(Mode.ALPHABET, 6, Rule.BOTH, true);
  }
}
