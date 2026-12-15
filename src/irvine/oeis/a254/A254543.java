package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254543
 * @author Gregory Morse
 */
public class A254543 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254543() {
    super(Mode.LENGTH, 5, Rule.NONPRIME, false);
  }
}
