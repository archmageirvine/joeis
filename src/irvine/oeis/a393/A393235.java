package irvine.oeis.a393;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.CarlitzCompositionTriangle;
import irvine.oeis.Sequence;
import irvine.oeis.triangle.Triangle;

/**
 * A393235 Triangle read by rows: T(n,k) is the number of ordered rooted trees with node weights summing to n that have k non-root nodes; such that the root has weight 0, non-root nodes have positive integer weights, and no two adjacent sibling nodes have the same weight.
 * @author Gregory Morse
 */
public class A393235 extends Triangle {

  private final Sequence mWords;
  private final boolean mZeroColumn;
  private final List<Z[]> mRowsByWeight = new ArrayList<>();

  /**
   * Construct the tree triangle for the given sibling words.
   * @param words word counts by weight and length, starting at weight one
   * @param zeroColumn whether the word triangle includes length zero
   */
  protected A393235(final Sequence words, final boolean zeroColumn) {
    mWords = words;
    mZeroColumn = zeroColumn;
  }

  /** Construct the sequence. */
  public A393235() {
    this(new CarlitzCompositionTriangle(CarlitzCompositionTriangle.Mode.LINEAR), false);
  }

  private final MemoryFunctionInt3<Z> mPower = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int e) {
      if (k == 0 || e == 0) {
        return n == 0 && k == 0 ? Z.ONE : Z.ZERO;
      }
      Z sum = get(n, k, e - 1);
      for (int j = 1; j <= k; ++j) {
        for (int i = j; i <= n - k + j; ++i) {
          sum = sum.add(mRowsByWeight.get(i - 1)[j].multiply(get(n - i, k - j, e - 1)));
        }
      }
      return sum;
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    while (mRowsByWeight.size() < n) {
      final Z[] counts = new Z[mRowsByWeight.size() + 2];
      for (int j = mZeroColumn ? 0 : 1; j < counts.length; ++j) {
        counts[j] = mWords.next();
      }
      mRowsByWeight.add(counts);
    }
    // Lagrange inversion for T = W(x, yT), with W counting sibling words.
    return mPower.get(n, k, k + 1).divide(k + 1);
  }
}
