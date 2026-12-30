package irvine.oeis.a076;

import irvine.math.z.Z;
import irvine.oeis.LinearCodeCounts;
import irvine.oeis.Sequence0;

/**
 * A076766 Number of inequivalent binary linear codes of length n. Also the number of nonisomorphic binary matroids on an n-set.
 * @author Gregory Morse
 */
public class A076766 extends Sequence0 {

  private final LinearCodeCounts mMatroids;
  private int mN = -1;

  protected A076766(final int q) {
    mMatroids = new LinearCodeCounts(q, false);
  }

  /** Construct the sequence. */
  public A076766() {
    this(2);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; 2 * k <= mN; ++k) {
      // Restore arbitrary loops, then pair ranks k and n-k by duality.
      Z t = Z.ZERO;
      for (int i = k; i <= mN; ++i) {
        t = t.add(mMatroids.count(i, k));
      }
      sum = sum.add(2 * k == mN ? t : t.multiply2());
    }
    return sum;
  }
}
