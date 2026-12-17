package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020589 Smallest nonempty set S containing prime divisors of 4k+3 for each k in S.
 * @author Georg Fischer
 */
public class A020589 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020589() {
    super(4, 3);
  }
}
