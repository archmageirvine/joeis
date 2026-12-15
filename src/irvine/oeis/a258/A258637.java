package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258637
 * @author Gregory Morse
 */
public class A258637 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258637() {
    super(Mode.LENGTH, 6, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
