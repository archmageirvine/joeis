package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020624 Smallest nonempty set S containing prime divisors of 9k+2 for each k in S.
 * @author Sean A. Irvine
 */
public class A020624 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020624() {
    super(9, 2, Z.TWO);
  }
}
