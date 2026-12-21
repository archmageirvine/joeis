package irvine.oeis.a293;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A293226 Restricted growth sequence transform of A293225, a filter combining two products, the other formed from the 1-digits (A293221) and the other from the 2-digits (A293222) present in the ternary expansions of proper divisors of n.
 * @author Gregory Morse
 */
public class A293226 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A293226() {
    super(1, new A293225());
  }
}
