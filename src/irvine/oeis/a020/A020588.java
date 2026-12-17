package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020588 Smallest nonempty set S containing prime divisors of 4k+2 for each k in S.
 * @author Georg Fischer
 */
public class A020588 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020588() {
    super(4, 2);
  }
}
