package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A105242 A nonsense sequence.
 * @author Gregory Morse
 */
public class A105242 extends Sequence1 {

  private final int[][] mSeed;
  private final int[][][] mMatrices;
  private final List<Integer> mIndex = new ArrayList<>(List.of(0, 0));

  protected A105242(final int[][] seed, final int[][] last) {
    mSeed = seed;
    final int d = seed.length;
    final int[][] cycle = new int[d][d];
    for (int i = 0; i < d; ++i) {
      cycle[i][(i + 1) % d] = 1;
    }
    mMatrices = new int[d][][];
    Arrays.fill(mMatrices, cycle);
    mMatrices[d - 1] = last;
  }

  /** Construct the sequence. */
  public A105242() {
    this(new int[][] {{0, 1}, {1, 1}}, new int[][] {{0, 1}, {1, 1}});
  }

  private void advance() {
    for (int i = 0; i < mIndex.size(); ++i) {
      final int j = mIndex.get(i) + 1;
      if (j < mSeed.length) {
        mIndex.set(i, j);
        return;
      }
      mIndex.set(i, 0);
    }
    mIndex.add(0);
  }

  @Override
  public Z next() {
    // The Mathematica Dot contracts the last index of M with the first of v.
    // Evaluate a single column slice instead of materializing the whole tensor.
    final int d = mSeed.length;
    Z[] v = new Z[d];
    for (int i = 0; i < d; ++i) {
      v[i] = Z.valueOf(mSeed[i][mIndex.get(0)]);
    }
    for (int k = 1; k < mIndex.size() - 1; ++k) {
      final Z[] next = new Z[d];
      for (int i = 0; i < d; ++i) {
        next[i] = Z.ZERO;
        for (int j = 0; j < d; ++j) {
          if (mMatrices[i][mIndex.get(k)][j] != 0) {
            next[i] = next[i].add(v[j].multiply(mMatrices[i][mIndex.get(k)][j]));
          }
        }
      }
      v = next;
    }
    final Z result = v[mIndex.get(mIndex.size() - 1)];
    advance();
    return result;
  }
}
