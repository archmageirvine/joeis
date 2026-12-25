package irvine.oeis.a347;

import irvine.oeis.transform.HalfPrimeFactors;

/**
 * A347044 Greatest divisor of n with half (rounded up) as many prime factors (counting multiplicity) as n.
 * @author Gregory Morse
 */
public class A347044 extends HalfPrimeFactors {

  /** Construct the sequence. */
  public A347044() {
    super(1, true, true);
  }
}
