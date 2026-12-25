package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A377386 Factorial-base Niven numbers (A118363) k such that m = k/f(k) and m/f(m) are also factorial-base Niven numbers, where f(k) = A034968(k) is the sum of digits in the factorial-base representation of k.
 * @author Gregory Morse
 */
public class A377386 extends FilterSequence {

  /** Construct the sequence. */
  public A377386() {
    super(1, new A377385(), A377386::third);
  }

  private static boolean third(final Z n) {
    final Z a = n.divide(FactorialDigitArithmetic.sum(n));
    final Z b = a.divide(FactorialDigitArithmetic.sum(a));
    return b.mod(FactorialDigitArithmetic.sum(b)) == 0;
  }
}
