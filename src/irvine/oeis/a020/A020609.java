package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020609 Smallest nonempty set S containing prime divisors of 7k+4 for each k in S.
 * @author Georg Fischer
 */
public class A020609 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020609() {
    super(7, 4);
  }
}
