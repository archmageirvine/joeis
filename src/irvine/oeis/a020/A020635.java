package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020635 Smallest nonempty set S containing prime divisors of 10k+7 for each k in S.
 * @author Sean A. Irvine
 */
public class A020635 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020635() {
    super(10, 7, Z.TWO);
  }
}
