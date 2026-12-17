package irvine.oeis.a119;

import irvine.oeis.a002.A002117;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A119333 Apery primes: primes formed from the concatenation of the initial decimal digits of Apery's constant zeta(3).
 * @author Georg Fischer
 */
public class A119333 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A119333() {
    super(new A002117(), 4);
  }
}
