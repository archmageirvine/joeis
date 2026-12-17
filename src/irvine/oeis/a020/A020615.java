package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020615 Smallest nonempty set S containing prime divisors of 8k+1 for each k in S.
 * @author Georg Fischer
 */
public class A020615 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020615() {
    super(8, 1, Z.TWO);
  }
}
