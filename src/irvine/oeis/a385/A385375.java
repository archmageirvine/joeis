package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A385375 Numbers k that can't be partitioned into tau(k) distinct parts.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A385375 extends FiniteSequence {

  /** Construct the sequence. */
  public A385375() {
    super(1, FINITE, new Z[0]);
    // By A374793, tau(k)^2 < k for k > 1260.
    for (int k = 1; k <= 1260; ++k) {
      final int t = Functions.SIGMA0.i(k);
      if (t * (t + 1) / 2 > k) {
        add(Z.valueOf(k));
      }
    }
  }
}
