package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258632
 * @author Gregory Morse
 */
public class A258632 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258632() {
    super(Mode.LENGTH, 1, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
