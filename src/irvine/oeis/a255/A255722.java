package irvine.oeis.a255;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A255722
 * @author Gregory Morse
 */
public class A255722 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A255722() {
    super(Mode.LENGTH, 7, Rule.NONPRIME, true);
  }
}
