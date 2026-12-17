package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020601 Smallest nonempty set S containing prime divisors of 5k+9 for each k in S.
 * @author Georg Fischer
 */
public class A020601 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020601() {
    super(5, 9);
  }
}
