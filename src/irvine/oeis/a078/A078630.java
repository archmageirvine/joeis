package irvine.oeis.a078;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.series.ShiftedAsymptotic;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078630 Numerators of coefficients of asymptotic expansion of probability p(n) (see A002816) in powers of 1/n.
 * @author Gregory Morse
 */
public class A078630 extends Sequence0 {

  // After Vaclav Kotesovec. Divide the recurrence by n falling 11.
  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private static final int[] A = {1, -2, -9, 8, 26, -4, -26, -8, 5, 6, 3};
  private static final int[] B = {2, 15, 18, -74, -148, 30, 204, 139, 18, -45, -30};
  private final ShiftedAsymptotic mExpansion;

  /** Construct the sequence. */
  public A078630() {
    final List<Series<Z>> weights = new ArrayList<>();
    Series<Z> factor = RING.one();
    for (int k = 0; k < A.length; ++k) {
      weights.add(RING.multiply(factor, RING.create(Z.valueOf(A[k]), Z.valueOf(B[k]))));
      factor = RING.shift(RING.divide(factor, RING.create(Z.ONE, Z.valueOf(-k - 1))), 1);
    }
    mExpansion = new ShiftedAsymptotic(weights);
  }

  protected Z select(final Q q) {
    return q.num();
  }

  @Override
  public Z next() {
    return select(mExpansion.next());
  }
}
