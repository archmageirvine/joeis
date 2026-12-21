package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198593 Odd numbers producing 10 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198593 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198593() {
    super(1, new A198592());
  }
}
