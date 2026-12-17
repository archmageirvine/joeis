package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020620 Smallest nonempty set S containing prime divisors of 8k+7 for each k in S.
 * @author Georg Fischer
 */
public class A020620 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020620() {
    super(8, 7, Z.TWO);
  }
}
