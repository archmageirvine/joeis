package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020590 Smallest nonempty set S containing prime divisors of 4k+5 for each k in S.
 * @author Georg Fischer
 */
public class A020590 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020590() {
    super(4, 5, Z.TWO);
  }
}
