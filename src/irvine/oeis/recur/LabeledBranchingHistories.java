package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Labeled histories permitting simultaneous binary or ternary branching events.
 * @author Gregory Morse
 */
public final class LabeledBranchingHistories {
  private final boolean mBinary;
  private final List<Z> mValues = new ArrayList<>(List.of(Z.ZERO, Z.ONE));

  /**
   * Choose the permitted branching degrees.
   * @param binary true to allow simultaneous binary events as well as ternary events
   */
  public LabeledBranchingHistories(final boolean binary) {
    mBinary = binary;
  }

  /**
   * Count histories with the required number of leaves.
   * @param n number of leaves
   * @return the count
   */
  public Z count(final int n) {
    while (mValues.size() <= n) {
      final int m = mValues.size();
      Z total = Z.ZERO;
      for (int b = 0; b <= (mBinary ? m / 2 : 0); ++b) {
        final Z binary = Functions.FACTORIAL.z(b).shiftLeft(b);
        for (int t = b == 0 ? 1 : 0; 2 * b + 3 * t <= m; ++t) {
          final Z denominator = binary.multiply(Functions.FACTORIAL.z(t)).multiply(Z.SIX.pow(t))
            .multiply(Functions.FACTORIAL.z(m - 2 * b - 3 * t));
          total = total.add(Functions.FACTORIAL.z(m).divide(denominator).multiply(mValues.get(m - b - 2 * t)));
        }
      }
      mValues.add(total);
    }
    return mValues.get(n);
  }
}
