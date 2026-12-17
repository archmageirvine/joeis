package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020614 Smallest nonempty set S containing prime divisors of 7k+10 for each k in S.
 * @author Georg Fischer
 */
public class A020614 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020614() {
    super(7, 10);
  }
}
