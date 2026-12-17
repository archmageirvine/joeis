package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020605 Smallest nonempty set S containing prime divisors of 6k+8 for each k in S.
 * @author Georg Fischer
 */
public class A020605 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020605() {
    super(6, 8);
  }
}
