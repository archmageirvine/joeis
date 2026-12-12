package irvine.oeis.a319;

import irvine.oeis.PrimeIndexFilter;

/**
 * A319165 Perfect powers whose prime indices are not relatively prime.
 * @author Gregory Morse
 */
public class A319165 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A319165() {
    super(1, p -> p.multiplicityGcd() > 1 && !p.gcd(0).isOne());
  }
}
