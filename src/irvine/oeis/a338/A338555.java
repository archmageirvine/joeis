package irvine.oeis.a338;

import irvine.oeis.PrimeIndexFilter;

/**
 * A338555 Numbers that are either a power of a prime or have relatively prime prime indices.
 * @author Gregory Morse
 */
public class A338555 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338555() {
    super(1, p -> p.distinct() <= 1 || p.gcd(0).isOne());
  }
}
