package irvine.oeis.a139;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A139285 Smallest nontrivial number m that when expressed in base n and then interpreted in base 10, is a multiple of the original number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A139285 extends FiniteSequence {

  private static long decimal(int n, final int base) {
    long value = 0;
    for (long place = 1; n > 0; place *= 10) {
      value += place * (n % base);
      n /= base;
    }
    return value;
  }

  /** Construct the sequence. */
  public A139285() {
    super(1, FINITE, new Z[0]);
    long unary = 1;
    int k = 1;
    do {
      unary = 10 * unary + 1;
      ++k;
    } while (unary % k != 0);
    add(Z.valueOf(k));
    for (int base = 2; base <= 9; ++base) {
      int n = base;
      while (decimal(n, base) % n != 0) {
        ++n;
      }
      add(Z.valueOf(n));
    }
  }
}
