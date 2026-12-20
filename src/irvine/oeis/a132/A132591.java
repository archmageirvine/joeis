package irvine.oeis.a132;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A132591 Number of hyperrings of order n.
 * @author Georg Fischer
 */
public class A132591 extends Sequence1 {

  private int mN = 0;
  private int mAll;
  private int[][] mImage;
  private boolean[][] mCommute;
  private final List<Integer> mMaps = new ArrayList<>();
  private final List<int[]> mTables = new ArrayList<>();

  // A translation is encoded by the nonempty image of each point.
  // Extend it to subsets by taking unions.
  private void prepare() {
    mMaps.clear();
    mAll = (1 << mN) - 1;
    final int size = 1 << (mN * mN);
    mImage = new int[size][mAll + 1];
    mCommute = new boolean[size][size];
    outer:
    for (int f = 0; f < size; ++f) {
      for (int i = 0; i < mN; ++i) {
        if (((f >>> (mN * i)) & mAll) == 0) {
          continue outer;
        }
      }
      mMaps.add(f);
      for (int s = 1; s <= mAll; ++s) {
        final int i = Integer.numberOfTrailingZeros(s);
        mImage[f][s] = mImage[f][s & (s - 1)] | ((f >>> (i * mN)) & mAll);
      }
    }
    for (final int f : mMaps) {
      for (final int g : mMaps) {
        boolean ok = true;
        for (int x = 1; x <= mAll; x <<= 1) {
          ok &= mImage[f][mImage[g][x]] == mImage[g][mImage[f][x]];
        }
        mCommute[f][g] = ok;
      }
    }
  }

  private int automorphisms(final int[] t) {
    final Permutation perm = new Permutation(mN);
    int[] p;
    int mask = 0;
    int bit = 1;
    while ((p = perm.next()) != null) {
      boolean ok = true;
      for (int i = 0; i < mN; ++i) {
        for (int j = 0; j < mN; ++j) {
          int v = 0;
          for (int s = mImage[t[i]][1 << j]; s != 0; s &= s - 1) {
            v |= 1 << p[Integer.numberOfTrailingZeros(s)];
          }
          ok &= v == mImage[t[p[i]]][1 << p[j]];
        }
      }
      if (ok) {
        mask |= bit;
      }
      bit <<= 1;
    }
    return mask;
  }

  // Associativity means every left translation commutes with every right one.
  private void generate(final int[] t, final int row) {
    if (row < mN) {
      for (final int f : mMaps) {
        t[row] = f;
        generate(t, row + 1);
      }
      return;
    }
    for (int j = 0; j < mN; ++j) {
      int col = 0;
      for (int i = 0; i < mN; ++i) {
        col |= mImage[t[i]][1 << j] << (i * mN);
      }
      for (int i = 0; i < mN; ++i) {
        if (!mCommute[t[i]][col]) {
          return;
        }
      }
      t[mN + j] = col;
    }
    t[2 * mN] = automorphisms(t);
    mTables.add(t.clone());
  }

  private boolean preserves(final int[] plus, final int[] f) {
    for (int i = 0; i < mN; ++i) {
      for (int j = 0; j < mN; ++j) {
        int sum = 0;
        for (int s = f[1 << i]; s != 0; s &= s - 1) {
          sum |= mImage[plus[Integer.numberOfTrailingZeros(s)]][f[1 << j]];
        }
        if (sum != f[mImage[plus[i]][1 << j]]) {
          return false;
        }
      }
    }
    return true;
  }

  private long count(final int[] plus) {
    for (int i = 0; i < 2 * mN; ++i) {
      if (mImage[plus[i]][mAll] != mAll) {
        return 0;
      }
    }
    // Both distributive laws hold if all translations preserve addition.
    final boolean[] valid = new boolean[mImage.length];
    for (final int f : mMaps) {
      valid[f] = preserves(plus, mImage[f]);
    }
    long sum = 0;
    outer:
    for (final int[] times : mTables) {
      for (int i = 0; i < 2 * mN; ++i) {
        if (!valid[times[i]]) {
          continue outer;
        }
      }
      sum += Integer.bitCount(plus[2 * mN] & times[2 * mN]);
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN > 3) {
      throw new UnsupportedOperationException();
    }
    prepare();
    mTables.clear();
    generate(new int[2 * mN + 1], 0);
    long sum = 0;
    for (final int[] plus : mTables) {
      sum += count(plus);
    }
    return Z.valueOf(sum).divide(Functions.FACTORIAL.z(mN));
  }
}
