package irvine.oeis.a317;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A317943 Filter sequence constructed from the coefficients of the Stern polynomials B(d,t) collected for each proper divisor d of n; Restricted growth sequence transform of A317942.
 * @author Gregory Morse
 */
public class A317943 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A317943() {
    super(1, new A317942());
  }
}
