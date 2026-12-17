package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020582 Smallest nonempty set S containing prime divisors of 3k+4 for each k in S.
 * @author Georg Fischer
 */
public class A020582 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020582() {
    super(3, 4);
  }
}
