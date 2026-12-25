package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A377385 Factorial-base Niven numbers (A118363) k such that k/f(k) is also a factorial-base Niven number, where f(k) = A034968(k) is the sum of digits in the factorial-base representation of k.
 * @author Gregory Morse
 */
public class A377385 extends FilterSequence {

  /** Construct the sequence. */
  public A377385() {
    super(1, new A000027(), A377385::doubleNiven);
  }

  private static boolean doubleNiven(final Z n) {
    final long s = FactorialDigitArithmetic.sum(n);
    if (n.mod(s) != 0) {
      return false;
    }
    final Z m = n.divide(s);
    return m.mod(FactorialDigitArithmetic.sum(m)) == 0;
  }
}
