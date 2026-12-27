package irvine.oeis.a293;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A293217 Restricted growth sequence transform of A293216, where A293216(n) = Product_{d|n, d&lt;n} A260443(d).
 * @author Gregory Morse
 */
public class A293217 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A293217() {
    super(1, new A293216());
  }
}
