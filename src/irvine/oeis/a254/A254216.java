package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254216 Number of length n 1..(6+2) arrays with no leading or trailing partial sum equal to a prime and no consecutive values equal.
 * @author Gregory Morse
 */
public class A254216 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254216() {
    super(Mode.ALPHABET, 8, Rule.BOTH, true);
  }
}
