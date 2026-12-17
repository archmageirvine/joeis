package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020627 Smallest nonempty set S containing prime divisors of 9k+5 for each k in S.
 * @author Georg Fischer
 */
public class A020627 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020627() {
    super(9, 5);
  }
}
