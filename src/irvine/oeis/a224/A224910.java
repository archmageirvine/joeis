package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A224910 Positive integer solutions to 1/p + 1/q + 1/r = 1 by lexicographic order.
 * @author Georg Fischer, Gregory Morse
 */
public class A224910 extends FiniteSequence {

  /**
   * Construct the ordered triples with reciprocal sum 1/d.
   * @param offset first index
   * @param d denominator
   */
  protected A224910(final int offset, final int d) {
    super(offset, FINITE, new Z[0]);
    for (int p = d + 1; p <= 3 * d; ++p) {
      // 1/q + 1/r = num/den with q <= r.
      final int num = p - d;
      final int den = d * p;
      for (int q = Math.max(p, den / num + 1); q * num <= 2 * den; ++q) {
        if (q * den % (q * num - den) == 0) {
          add(Z.valueOf(p));
          add(Z.valueOf(q));
          add(Z.valueOf(q * den / (q * num - den)));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A224910() {
    this(0, 1);
  }
}
