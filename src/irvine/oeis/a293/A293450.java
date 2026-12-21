package irvine.oeis.a293;

import irvine.oeis.a010.A010872;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A293450 Restricted growth sequence transform of (3*A293225(n) + A010872(n)), a filter combining (n mod 3) with two products, the other formed from the 1-digits (A293221) and the other from the 2-digits (A293222) present in the ternary expansions of proper divisors of n.
 * @author Gregory Morse
 */
public class A293450 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A293450() {
    super(1, new A293225(), new A010872().skip(1));
  }
}
