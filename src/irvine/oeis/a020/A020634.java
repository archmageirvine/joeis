package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020634 Smallest nonempty set S containing prime divisors of 10k+4 for each k in S.
 * @author Georg Fischer
 */
public class A020634 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020634() {
    super(10, 4);
  }
}
