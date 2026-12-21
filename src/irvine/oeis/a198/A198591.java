package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198591 Odd numbers producing 8 odd numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A198591 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198591() {
    super(1, new A198590());
  }
}
