package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020637 Smallest nonempty set S containing prime divisors of 10k+9 for each k in S.
 * @author Sean A. Irvine
 */
public class A020637 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020637() {
    super(10, 9, Z.TWO);
  }
}
