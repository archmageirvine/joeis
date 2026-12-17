package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020612 Smallest nonempty set S containing prime divisors of 7k+8 for each k in S.
 * @author Georg Fischer
 */
public class A020612 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020612() {
    super(7, 8);
  }
}
