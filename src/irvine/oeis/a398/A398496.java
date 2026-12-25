package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A398496 a(n) is the least k &gt; 0 such that k*n is a factorial base Niven number.
 * @author Gregory Morse
 */
public class A398496 extends LambdaSequence {

  /** Construct the sequence. */
  public A398496() {
    super(1, n -> find(n));
  }

  private static Z find(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z m = Z.valueOf(n);
    for (long k = 1; ; ++k, m = m.add(n)) {
      if (m.mod(FactorialDigitArithmetic.sum(m)) == 0) {
        return Z.valueOf(k);
      }
    }
  }
}
