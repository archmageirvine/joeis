package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A403535 allocated for Silviya Ivanova.
 * @author Sean A. Irvine
 */
public class A403535 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403535() {
    super(1, 60, k -> {
      final Z t = Functions.SIGMA0.z(k * k);
      for (long j = k * k + 1; j < (k + 1) * (k + 1); ++j) {
        if (Functions.SIGMA0.z(j).compareTo(t) >= 0) {
          return false;
        }
      }
      return true;
    });
  }
}
