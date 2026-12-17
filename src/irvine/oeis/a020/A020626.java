package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020626 Smallest nonempty set S containing prime divisors of 9k+4 for each k in S.
 * @author Sean A. Irvine
 */
public class A020626 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020626() {
    super(9, 4, Z.TWO);
  }
}
