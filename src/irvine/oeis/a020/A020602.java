package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020602 Smallest nonempty set S containing prime divisors of 6k+1 for each k in S.
 * @author Georg Fischer
 */
public class A020602 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020602() {
    super(6, 1, Z.TWO);
  }
}
