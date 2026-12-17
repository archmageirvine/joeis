package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020575 Smallest nonempty set S containing prime divisors of 2k + 1 for each k in S.
 * @author Georg Fischer
 */
public class A020575 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020575() {
    super(2, 1);
  }
}
