package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020621 Smallest nonempty set S containing prime divisors of 8k+9 for each k in S.
 * @author Sean A. Irvine
 */
public class A020621 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020621() {
    super(8, 9, Z.TWO);
  }
}
