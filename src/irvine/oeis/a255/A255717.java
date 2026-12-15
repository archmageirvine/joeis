package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255717
 * @author Gregory Morse
 */
public class A255717 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255717() {
    super(Mode.LENGTH, 2, Rule.NONPRIME, true);
  }
}
