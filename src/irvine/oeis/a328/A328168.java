package irvine.oeis.a328;

import irvine.oeis.PrimeIndexFilter;

/**
 * A328168 Numbers whose prime indices minus 1 are relatively prime.
 * @author Gregory Morse
 */
public class A328168 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328168() {
    super(1, p -> p.gcd(-1).isOne());
  }
}
