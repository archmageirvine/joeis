package irvine.oeis.a336;

import irvine.oeis.FactorExponentChains;

/**
 * A336941 Number of strict chains of divisors starting with the superprimorial A006939(n) and ending with 1.
 * @author Gregory Morse
 */
public class A336941 extends FactorExponentChains {

  /** Construct the sequence. */
  public A336941() {
    super(false, true);
  }
}
