package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020604 Smallest nonempty set S containing prime divisors of 6k+7 for each k in S.
 * @author Georg Fischer
 */
public class A020604 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020604() {
    super(6, 7, Z.TWO);
  }
}
