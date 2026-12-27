package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A270843 Number of nonisomorphic edge colorings of the Petersen graph with exactly n colors.
 * @author Georg Fischer, Gregory Morse
 */
public class A270843 extends FiniteSequence {

  /** Construct the sequence. */
  public A270843() {
    super(1, FINITE, new Z[0]);
    // Binomial inversion: choose which colors are actually used.
    final A270842 colors = new A270842();
    final Z[] counts = new Z[16];
    counts[0] = Z.ZERO;
    for (int n = 1; n <= 15; ++n) {
      counts[n] = colors.next();
      for (int k = n; k > 0; --k) {
        counts[k - 1] = counts[k].subtract(counts[k - 1]);
      }
      add(counts[0]);
    }
  }
}
