package irvine.oeis.a086;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086069 Records in A086068.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086069 extends FiniteSequence {

  // Put the smallest nonzero digit first, followed by all remaining digits in order.
  private static long least(final int mask) {
    if (mask == 1) {
      return 0;
    }
    final int first = Integer.numberOfTrailingZeros(mask & ~1);
    long n = first;
    for (int k = 0; k < 10; ++k) {
      if (k != first && (mask & (1 << k)) != 0) {
        n = 10 * n + k;
      }
    }
    return n;
  }

  protected A086069(final boolean positions) {
    super(1, FINITE, new Z[0]);
    long record = -1;
    for (int mask = 1; mask < 1 << 10; ++mask) {
      final long t = least(mask);
      if (t > record) {
        record = t;
        add(Z.valueOf(positions ? mask : t));
      }
    }
  }

  /** Construct the sequence. */
  public A086069() {
    this(false);
  }
}
