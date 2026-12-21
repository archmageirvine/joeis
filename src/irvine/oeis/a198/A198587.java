package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198587 Odd numbers producing 4 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198587 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198587() {
    super(1, new A198584());
  }
}
