package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020576 Smallest nonempty set S containing prime divisors of 2k+3 for each k in S.
 * @author Georg Fischer
 */
public class A020576 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020576() {
    super(2, 3, Z.TWO);
  }
}
