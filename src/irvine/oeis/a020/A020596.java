package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020596 Smallest nonempty set S containing prime divisors of 5k+2 for each k in S.
 * @author Georg Fischer
 */
public class A020596 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020596() {
    super(5, 2, Z.TWO);
  }
}
