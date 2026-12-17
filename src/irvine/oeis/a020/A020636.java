package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020636 Smallest nonempty set S containing prime divisors of 10k+8 for each k in S.
 * @author Georg Fischer
 */
public class A020636 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020636() {
    super(10, 8);
  }
}
