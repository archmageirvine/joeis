package irvine.oeis.a079;

import java.util.ArrayList;

import irvine.math.api.Matrix;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A079507 Triangle T(n,k) read by rows; related to number of preorders.
 * @author Gregory Morse
 */
public class A079507 extends Sequence1 {

  // Kreweras, Section 4.3: surjective strictly alternating words
  // x1 < x2 > x3 < ... < x(2n) > x1 on r letters, 2 <= r <= 2n.
  private final ArrayList<Z> mCounts = new ArrayList<>();
  private int mN = 0;

  @Override
  public Z next() {
    if (mCounts.size() > 2 * mN || mN == 0) {
      ++mN;
      mCounts.clear();
      mCounts.add(Z.ZERO);
      mCounts.add(Z.ZERO);
    }
    // Adjacent peaks of heights i+2 and j+2 allow min(i,j)+1 valleys.
    final int d = mCounts.size() - 1;
    final Matrix<Z> m = new DefaultMatrix<>(d, d, Z.ZERO);
    for (int i = 0; i < d; ++i) {
      for (int j = 0; j < d; ++j) {
        m.set(i, j, Z.valueOf(Math.min(i, j) + 1));
      }
    }
    final MatrixRing<Z> ring = new MatrixRing<>(d, Integers.SINGLETON);
    final Matrix<Z> power = ring.pow(m, mN);
    Z trace = Z.ZERO;
    for (int i = 0; i < d; ++i) {
      trace = trace.add(power.get(i, i));
    }
    mCounts.add(trace);
    return InverseBinomialTransformSequence.inverseBinomial(mCounts, mCounts.size());
  }
}
