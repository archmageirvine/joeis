package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020580 Smallest nonempty set S containing prime divisors of 2k+9 for each k in S.
 * @author Georg Fischer
 */
public class A020580 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020580() {
    super(2, 9);
  }
}
