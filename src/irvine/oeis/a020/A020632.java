package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020632 Smallest nonempty set S containing prime divisors of 10k+1 for each k in S.
 * @author Georg Fischer
 */
public class A020632 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020632() {
    super(10, 1, Z.TWO);
  }
}
