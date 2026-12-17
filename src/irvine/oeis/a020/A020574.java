package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020574 Smallest nonempty set S containing prime divisors of k + 10 for each k in S.
 * @author Georg Fischer
 */
public class A020574 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020574() {
    super(1, 10);
  }
}
