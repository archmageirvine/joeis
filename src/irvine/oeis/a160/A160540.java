package irvine.oeis.a160;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A160540 The number of distinct n X n panmagic = pandiagonal = diabolic = Nasik squares, not counting rotations, reflections, or row/column cyclings of others, with the additional property that each i X j rectangle, including each "wrap-around" i X j rectangle, where i and j are positive integers whose product is n, also sums to the magic constant A006003(n) = n(n^2+1)/2.
 * @author Georg Fischer
 */
public class A160540 extends Sequence1 {

  private int mN = 0;
  private int mSum;
  private int[] mSquare;
  private boolean[] mUsed;
  private int[][][] mLines;

  private void add(final ArrayList<ArrayList<int[]>> lines, final int[] cells) {
    Arrays.sort(cells);
    lines.get(cells[mN - 1]).add(cells);
  }

  private long search(final int pos) {
    if (pos == mSquare.length) {
      return 1;
    }
    int lo = 1;
    int hi = mSquare.length;
    for (final int[] line : mLines[pos]) {
      int v = mSum;
      for (int j = 0; j < mN - 1; ++j) {
        v -= mSquare[line[j]];
      }
      if (v < lo || v > hi || mUsed[v]) {
        return 0;
      }
      lo = v;
      hi = v;
    }
    long count = 0;
    for (int k = lo; k <= hi; ++k) {
      if (!mUsed[k]) {
        mUsed[k] = true;
        mSquare[pos] = k;
        count = Math.addExact(count, search(pos + 1));
        mUsed[k] = false;
      }
    }
    return count;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    mSum = mN * (mN * mN + 1) / 2;
    mSquare = new int[mN * mN];
    mUsed = new boolean[mSquare.length + 1];
    // Index each required sum by the last cell filled in row-major order.
    final ArrayList<ArrayList<int[]>> lines = new ArrayList<>();
    for (int i = 0; i < mSquare.length; ++i) {
      lines.add(new ArrayList<>());
    }
    for (int r = 0; r < mN; ++r) {
      final int[] down = new int[mN];
      final int[] up = new int[mN];
      for (int j = 0; j < mN; ++j) {
        down[j] = (r + j) % mN * mN + j;
        up[j] = (r + mN - j) % mN * mN + j;
      }
      add(lines, down);
      add(lines, up);
    }
    for (int w = 1; w <= mN; ++w) {
      if (mN % w == 0) {
        for (int r = 0; r < (w == 1 ? 1 : mN); ++r) {
          for (int c = 0; c < (w == mN ? 1 : mN); ++c) {
            final int[] cells = new int[mN];
            for (int j = 0; j < mN; ++j) {
              cells[j] = (r + j / w) % mN * mN + (c + j % w) % mN;
            }
            add(lines, cells);
          }
        }
      }
    }
    mLines = lines.stream().map(l -> l.toArray(new int[0][])).toArray(int[][][]::new);
    // Translate 1 to the origin. Rotations and reflections act freely for n >= 3.
    mSquare[0] = 1;
    mUsed[1] = true;
    return Z.valueOf(search(1)).divide(8);
  }
}
