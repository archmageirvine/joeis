package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402688 allocated for Alper Ferudun.
 * @author Sean A. Irvine
 */
public class A402688 extends Sequence1 {

  // After Alper Ferudun

  private final ArrayList<Z> mT = new ArrayList<>();
  private final ArrayList<Z> mD = new ArrayList<>();
  // Current row of Pascal's triangle.
  private final ArrayList<Z> mC = new ArrayList<>();

  private int mN = -1;
  private int mJ = 0;

  // Running sum of D[0..n].
  private Z mV = Z.ZERO;

  /** Construct the sequence. */
  public A402688() {
    mC.add(Z.ONE);
    mT.add(Z.ZERO);
    mD.add(Z.ZERO);
  }

  private static void ensureSize(final ArrayList<Z> a, final int n) {
    while (a.size() <= n) {
      a.add(Z.ZERO);
    }
  }

  /**
   * Process the current value of j.
   */
  private void process() {
    final int j = mJ;
    final int s = (3 * j + 3) / 2;
    ensureSize(mD, s);
    mD.set(s, mD.get(s).add(Z.ONE.shiftLeft(j)));
    for (int n = j + 1; n < s; ++n) {
      final int b = 3 * j - 2 * n + 2;
      final int start = (n - 1 - j) % b;
      Z sum = Z.ZERO;
      for (int k = start; k < mC.size(); k += b) {
        sum = sum.add(mC.get(k));
      }
      ensureSize(mT, n);
      mT.set(n, mT.get(n).add(sum.multiply(b)));
    }
    // Advance to the next row of Pascal's triangle.
    mC.add(Z.ONE);
    for (int k = mC.size() - 2; k > 0; --k) {
      mC.set(k, mC.get(k).add(mC.get(k - 1)));
    }
    ++mJ;
  }

  @Override
  public Z next() {
    ++mN;
    // Process all j <= n-1.
    while (mJ < mN) {
      process();
    }
    ensureSize(mT, mN);
    ensureSize(mD, mN);
    mV = mV.add(mD.get(mN));
    return Z.ONE.add(mT.get(mN)).add(mV);
  }
}
