package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254542
 * @author Gregory Morse
 */
public class A254542 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254542() {
    super(Mode.LENGTH, 4, Rule.NONPRIME, false);
  }
}
