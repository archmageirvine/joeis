package irvine.oeis.a300;

import irvine.oeis.a297.A297174;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A300250 Restricted growth sequence transform of A297174: a filter sequence recording the prime signatures of divisors of n, with divisors ordered by their magnitude.
 * @author Gregory Morse
 */
public class A300250 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A300250() {
    super(1, new A297174());
  }
}
