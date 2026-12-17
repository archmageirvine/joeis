package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020633 Smallest nonempty set S containing prime divisors of 10k+3 for each k in S.
 * @author Sean A. Irvine
 */
public class A020633 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020633() {
    super(10, 3, Z.TWO);
  }
}
