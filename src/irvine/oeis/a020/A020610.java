package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020610 Smallest nonempty set S containing prime divisors of 7k+5 for each k in S.
 * @author Georg Fischer
 */
public class A020610 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020610() {
    super(7, 5);
  }
}
