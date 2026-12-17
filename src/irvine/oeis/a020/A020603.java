package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020603 Smallest nonempty set S containing prime divisors of 6k+5 for each k in S.
 * @author Sean A. Irvine
 */
public class A020603 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020603() {
    super(6, 5, Z.TWO);
  }
}
