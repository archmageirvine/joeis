package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020578 Smallest nonempty set S containing prime divisors of 2k+7 for each k in S.
 * @author Georg Fischer
 */
public class A020578 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020578() {
    super(2, 7);
  }
}
