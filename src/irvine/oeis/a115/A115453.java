package irvine.oeis.a115;

import irvine.oeis.a002.A002193;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A115453 Primes formed from the initial digits of sqrt(2).
 * @author Georg Fischer
 */
public class A115453 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A115453() {
    super(new A002193(), 3);
  }
}
