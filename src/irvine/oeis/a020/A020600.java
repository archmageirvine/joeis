package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020600 Smallest nonempty set S containing prime divisors of 5k+8 for each k in S.
 * @author Georg Fischer
 */
public class A020600 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020600() {
    super(5, 8, Z.TWO);
  }
}
