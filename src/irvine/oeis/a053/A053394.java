package irvine.oeis.a053;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A053394 The full list of 3-Kaprekar numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A053394 extends FiniteSequence {

  protected A053394(final int digits) {
    super(1, FINITE, new Z[0]);
    final long base = Z.TEN.pow(digits).longValueExact();
    for (long k = 1; k < base; ++k) {
      final long square = Math.multiplyExact(k, k);
      if (square / base + square % base == k) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A053394() {
    this(3);
  }
}
