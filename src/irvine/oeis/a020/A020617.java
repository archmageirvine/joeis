package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020617 Smallest nonempty set S containing prime divisors of 8k+3 for each k in S.
 * @author Sean A. Irvine
 */
public class A020617 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020617() {
    super(8, 3, Z.TWO);
  }
}
