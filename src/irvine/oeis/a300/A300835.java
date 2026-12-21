package irvine.oeis.a300;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A300835 Restricted growth sequence transform of A300834, product_{d|n, d&lt;n} A019565(A003714(d)); Filter sequence related to Zeckendorf-representations of proper divisors of n.
 * @author Gregory Morse
 */
public class A300835 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A300835() {
    super(1, new A300834());
  }
}
