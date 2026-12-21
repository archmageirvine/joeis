package irvine.oeis.a198;

import irvine.oeis.OddCollatzPreimages;

/**
 * A198584 Odd numbers producing exactly 3 odd numbers under the Collatz (3x+1) iterations.
 * @author Gregory Morse
 */
public class A198584 extends OddCollatzPreimages {

  /** Construct the sequence. */
  public A198584() {
    super(1, new A198586());
  }
}
