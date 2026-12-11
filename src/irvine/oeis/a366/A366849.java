package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366849 Odd numbers whose halved even prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A366849 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366849() {
    super(1, p -> !p.containsOne() && p.parityGcd(false).isOne());
  }
}
