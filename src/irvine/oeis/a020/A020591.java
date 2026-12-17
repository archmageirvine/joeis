package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020591 Smallest nonempty set S containing prime divisors of 4k+6 for each k in S.
 * @author Georg Fischer
 */
public class A020591 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020591() {
    super(4, 6);
  }
}
