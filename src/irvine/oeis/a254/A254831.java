package irvine.oeis.a254;

import irvine.oeis.RestrictedPartialSumArray;

/**
 * A254831
 * @author Gregory Morse
 */
public class A254831 extends RestrictedPartialSumArray {

  /** Construct the sequence. */
  public A254831() {
    super(Mode.LENGTH, 4, Rule.DIVISIBLE, false, 2, 3, 5);
  }
}
