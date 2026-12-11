package irvine.oeis.a335;

import irvine.oeis.PrimeIndexFilter;

/**
 * A335433 Numbers whose multiset of prime indices is separable.
 * @author Gregory Morse
 */
public class A335433 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A335433() {
    super(1, p -> p.separable());
  }
}
