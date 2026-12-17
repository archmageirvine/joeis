package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020587 Smallest nonempty set S containing prime divisors of 4k+1 for each k in S.
 * @author Georg Fischer
 */
public class A020587 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020587() {
    super(4, 1);
  }
}
