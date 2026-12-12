package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366848 Odd numbers whose odd prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A366848 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366848() {
    super(1, p -> !p.containsOne() && p.parityGcd(true).isOne());
  }
}
