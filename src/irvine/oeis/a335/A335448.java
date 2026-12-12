package irvine.oeis.a335;

import irvine.oeis.PrimeIndexFilter;

/**
 * A335448 Numbers whose prime indices are inseparable.
 * @author Gregory Morse
 */
public class A335448 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A335448() {
    super(1, p -> !p.separable());
  }
}
