package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254541
 * @author Gregory Morse
 */
public class A254541 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254541() {
    super(Mode.LENGTH, 3, Rule.NONPRIME, false);
  }
}
