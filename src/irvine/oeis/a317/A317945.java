package irvine.oeis.a317;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A317945 Filter sequence constructed from the coefficients of the Stern polynomials B(d,t) collected for each divisor d of n. Restricted growth sequence transform of A317944.
 * @author Gregory Morse
 */
public class A317945 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A317945() {
    super(1, new A317944());
  }
}
