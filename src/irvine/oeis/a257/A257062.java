package irvine.oeis.a257;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A257062
 * @author Gregory Morse
 */
public class A257062 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A257062() {
    super(Mode.ARRAY, 0, Rule.DIVISIBLE, false, 2, 3);
  }
}
