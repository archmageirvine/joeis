package irvine.oeis.a347;

import irvine.oeis.transform.HalfPrimeFactors;

/**
 * A347045 Smallest divisor of n with exactly half as many prime factors (counting multiplicity) as n, or 1 if there are none.
 * @author Gregory Morse
 */
public class A347045 extends HalfPrimeFactors {

  /** Construct the sequence. */
  public A347045() {
    super(1, false, false);
  }
}
