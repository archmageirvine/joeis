package irvine.oeis.a347;

import irvine.oeis.transform.HalfPrimeFactors;

/**
 * A347043 Smallest divisor of n with half (rounded up) as many prime factors (counting multiplicity) as n.
 * @author Gregory Morse
 */
public class A347043 extends HalfPrimeFactors {

  /** Construct the sequence. */
  public A347043() {
    super(1, false, true);
  }
}
