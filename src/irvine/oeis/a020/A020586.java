package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020586 Smallest nonempty set S containing prime divisors of 3k+8 for each k in S.
 * @author Georg Fischer
 */
public class A020586 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020586() {
    super(3, 8);
  }
}
