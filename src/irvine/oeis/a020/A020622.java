package irvine.oeis.a020;

import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020622 Smallest nonempty set S containing prime divisors of 8k+10 for each k in S.
 * @author Georg Fischer
 */
public class A020622 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020622() {
    super(8, 10);
  }
}
