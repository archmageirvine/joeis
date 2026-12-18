package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020611 Smallest nonempty set S containing prime divisors of 7k+6 for each k in S.
 * @author Sean A. Irvine
 */
public class A020611 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020611() {
    super(7, 6, Z.FIVE);
  }
}
