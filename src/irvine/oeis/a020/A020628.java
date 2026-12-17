package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020628 Smallest nonempty set S containing prime divisors of 9k+6 for each k in S.
 * @author Georg Fischer
 */
public class A020628 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020628() {
    super(9, 6);
  }
}
