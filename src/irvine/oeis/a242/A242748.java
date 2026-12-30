package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A242748 Number of ordered ways to write n = k + m with 0 &lt; k &lt;= m such that k is a primitive root modulo prime(k) and m is a primitive root modulo prime(m).
 * @author Gregory Morse
 */
public class A242748 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A242748() {
    super(1, k -> {
      if (k == 0) {
        return false;
      }
      final long p = Functions.PRIME.l(k);
      return Functions.ORDER.l(p, k) == p - 1;
    });
  }
}
