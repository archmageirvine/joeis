package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020629 Smallest nonempty set S containing prime divisors of 9k+7 for each k in S.
 * @author Georg Fischer
 */
public class A020629 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020629() {
    super(9, 7);
  }
}
