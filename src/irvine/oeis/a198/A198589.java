package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198589 Odd numbers producing 6 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198589 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198589() {
    super(1, new A198588());
  }
}
