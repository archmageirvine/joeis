package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255719
 * @author Gregory Morse
 */
public class A255719 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255719() {
    super(Mode.LENGTH, 4, Rule.NONPRIME, true);
  }
}
