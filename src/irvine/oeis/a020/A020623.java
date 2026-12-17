package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020623 Smallest nonempty set S containing prime divisors of 9k+1 for each k in S.
 * @author Georg Fischer
 */
public class A020623 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020623() {
    super(9, 1);
  }
}
