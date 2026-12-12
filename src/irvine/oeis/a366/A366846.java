package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366846 Numbers whose odd prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A366846 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366846() {
    super(1, p -> p.parityGcd(true).isOne());
  }
}
