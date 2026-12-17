package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A101599 a(n) = binomial coefficient C(m,k) with minimal (m,k) and exactly n distinct digits in decimal representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A101599 extends FiniteSequence {

  /** Construct the sequence. */
  public A101599() {
    super(1, FINITE, new Z[0]);
    final Z[] first = new Z[10];
    int remaining = first.length;
    for (int m = 0; remaining > 0; ++m) {
      for (int k = 0; k <= m / 2; ++k) {
        final Z value = Functions.BINOMIAL.z(m, k);
        final int index = Functions.DISTINCT_DIGIT_COUNT.i(value) - 1;
        if (first[index] == null) {
          first[index] = value;
          --remaining;
        }
      }
    }
    for (final Z term : first) {
      add(term);
    }
  }
}
