package irvine.oeis.a258;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A258636
 * @author Gregory Morse
 */
public class A258636 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A258636() {
    super(Mode.LENGTH, 5, Rule.DIVISIBLE, false, 2, 3, 5, 7);
  }
}
