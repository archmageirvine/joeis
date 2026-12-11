package irvine.oeis.a366;

import irvine.oeis.PrimeIndexFilter;

/**
 * A366847 Numbers whose halved even prime indices are nonempty and relatively prime.
 * @author Gregory Morse
 */
public class A366847 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A366847() {
    super(1, p -> p.parityGcd(false).isOne());
  }
}
