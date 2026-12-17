package irvine.oeis.a118;

import irvine.oeis.a006.A006752;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A118329 Catalan-primes: primes formed from the concatenation of initial decimal digits of Catalan's constant.
 * @author Georg Fischer
 */
public class A118329 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A118329() {
    super(new A006752(), 2);
  }
}
