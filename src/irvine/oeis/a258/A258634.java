package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258634
 * @author Gregory Morse
 */
public class A258634 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258634() {
    super(Mode.LENGTH, 3, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
