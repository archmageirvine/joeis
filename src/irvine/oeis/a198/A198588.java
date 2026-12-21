package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198588 Odd numbers producing 5 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198588 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198588() {
    super(1, new A198587());
  }
}
