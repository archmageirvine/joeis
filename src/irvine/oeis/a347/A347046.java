package irvine.oeis.a347;

import irvine.oeis.transform.HalfPrimeFactors;

/**
 * A347046 Greatest divisor of n with exactly half as many prime factors (counting multiplicity) as n, or 1 if there are none.
 * @author Gregory Morse
 */
public class A347046 extends HalfPrimeFactors {

  /** Construct the sequence. */
  public A347046() {
    super(1, true, false);
  }
}
