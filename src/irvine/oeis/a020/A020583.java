package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020583 Smallest nonempty set S containing prime divisors of 3k+5 for each k in S.
 * @author Georg Fischer
 */
public class A020583 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020583() {
    super(3, 5);
  }
}
