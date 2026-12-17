package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020618 Smallest nonempty set S containing prime divisors of 8k+5 for each k in S.
 * @author Georg Fischer
 */
public class A020618 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020618() {
    super(8, 5, Z.TWO);
  }
}
