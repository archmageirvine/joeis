package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A080495 a(1) = 1, a(2) = 12, a(n) = smallest multiple of a(n-1) beginning with the least significant digit of a(n-1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A080495 extends FiniteSequence {

  /** Construct the sequence. */
  public A080495() {
    super(1, FINITE, Z.ONE, Z.valueOf(12));
    long n = 12;
    while (n % 10 != 0) {
      long t = n;
      while (Long.toString(t).charAt(0) - '0' != n % 10) {
        t += n;
      }
      add(Z.valueOf(t));
      n = t;
    }
  }
}
