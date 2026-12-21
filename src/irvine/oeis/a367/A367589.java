package irvine.oeis.a367;

import irvine.oeis.PrimeIndexFilter;

/**
 * A367589 Numbers with exactly two distinct prime factors, both appearing with different exponents.
 * @author Gregory Morse
 */
public class A367589 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A367589() {
    super(1, p -> p.distinct() == 2 && !p.uniform());
  }
}
