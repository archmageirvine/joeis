package irvine.oeis.a367;

import irvine.oeis.PrimeIndexFilter;

/**
 * A367590 Numbers with exactly two distinct prime factors, both appearing with the same exponent.
 * @author Gregory Morse
 */
public class A367590 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A367590() {
    super(1, p -> p.distinct() == 2 && p.uniform());
  }
}
