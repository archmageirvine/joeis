package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A267647 a(n) = g_n(4), where g is the weak Goodstein function defined in A266202.
 * @author Georg Fischer, Gregory Morse
 */
public class A267647 extends FiniteSequence {

  A267647(final int start) {
    super(0, FINITE, new Z[0]);
    int n = start;
    add(Z.valueOf(n));
    for (int base = 2; n > 0; ++base) {
      int next = 0;
      int power = 1;
      for (int m = n; m > 0; m /= base) {
        next += (m % base) * power;
        power *= base + 1;
      }
      n = next - 1;
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A267647() {
    this(4);
  }
}
