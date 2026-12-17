package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020631 Smallest nonempty set S containing prime divisors of 9k+10 for each k in S.
 * @author Sean A. Irvine
 */
public class A020631 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020631() {
    super(9, 10, Z.TWO);
  }
}
