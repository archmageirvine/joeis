package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020630 Smallest nonempty set S containing prime divisors of 9k+8 for each k in S.
 * @author Sean A. Irvine
 */
public class A020630 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020630() {
    super(9, 8, Z.TWO);
  }
}
