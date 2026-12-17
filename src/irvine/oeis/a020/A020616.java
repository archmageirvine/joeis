package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020616 Smallest nonempty set S containing prime divisors of 8k+2 for each k in S.
 * @author Georg Fischer
 */
public class A020616 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020616() {
    super(8, 2);
  }
}
