package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020597 Smallest nonempty set S containing prime divisors of 5k+3 for each k in S.
 * @author Georg Fischer
 */
public class A020597 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020597() {
    super(5, 3);
  }
}
