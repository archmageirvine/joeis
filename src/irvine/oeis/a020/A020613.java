package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020613 Smallest nonempty set S containing prime divisors of 7k+9 for each k in S.
 * @author Georg Fischer
 */
public class A020613 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020613() {
    super(7, 9);
  }
}
