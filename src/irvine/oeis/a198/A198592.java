package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198592 Odd numbers producing 9 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198592 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198592() {
    super(1, new A198591());
  }
}
