package irvine.oeis.a319;

import irvine.oeis.PrimeIndexFilter;

/**
 * A319180 Perfect powers whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A319180 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A319180() {
    super(1, p -> p.multiplicityGcd() > 1 && p.gcd(0).isOne());
  }
}
