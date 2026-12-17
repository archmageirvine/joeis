package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020581 Smallest nonempty set S containing prime divisors of 3k+1 for each k in S.
 * @author Georg Fischer
 */
public class A020581 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020581() {
    super(3, 1);
  }
}
