package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198590 Odd numbers producing 7 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198590 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198590() {
    super(1, new A198589());
  }
}
