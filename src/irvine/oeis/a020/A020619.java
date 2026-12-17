package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020619 Smallest nonempty set S containing prime divisors of 8k+6 for each k in S.
 * @author Georg Fischer
 */
public class A020619 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020619() {
    super(8, 6);
  }
}
