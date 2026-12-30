package irvine.oeis.a211;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.ColexPartitionTriangle;

/**
 * A211352 Refined triangle A211356: T(n,k) is the number of partitions up to rotation of an n-set that are of type k (k-th integer partition, defined by A194602).
 * @author Gregory Morse
 */
public class A211352 extends ColexPartitionTriangle {

  private final boolean mNoncrossing;
  private final boolean mReflect;
  private final Map<String, Z> mCounts = new HashMap<>();
  private int[] mWord = new int[0];
  private int[] mLabels;

  /**
   * Construct the orbit count.
   * @param noncrossing restrict to noncrossing partitions
   * @param reflect identify mirror images
   */
  protected A211352(final boolean noncrossing, final boolean reflect) {
    super(1, 1, false);
    mNoncrossing = noncrossing;
    mReflect = reflect;
  }

  /** Construct the sequence. */
  public A211352() {
    this(false, false);
  }

  // Compare a rotated or reflected word after relabeling blocks by first occurrence.
  private boolean smaller(final int start, final int step) {
    Arrays.fill(mLabels, -1);
    int next = 0;
    int pos = start;
    for (final int v : mWord) {
      final int b = mWord[pos];
      if (mLabels[b] < 0) {
        mLabels[b] = next++;
      }
      if (mLabels[b] != v) {
        return mLabels[b] < v;
      }
      pos = (pos + step) % mWord.length;
    }
    return false;
  }

  private void search(final int pos, final int blocks) {
    if (pos == mWord.length) {
      for (int k = 0; k < pos; ++k) {
        if ((k > 0 && smaller(k, 1)) || (mReflect && smaller(k, pos - 1))) {
          return;
        }
      }
      final int[] sizes = new int[blocks];
      for (final int b : mWord) {
        ++sizes[b];
      }
      Arrays.sort(sizes);
      mCounts.merge(Arrays.toString(sizes), Z.ONE, Z::add);
      return;
    }
    for (int b = 0; b <= blocks; ++b) {
      if (mNoncrossing && b < blocks) {
        // Returning to an earlier block closes every intervening block.
        int k = pos - 1;
        while (mWord[k] > b) {
          --k;
        }
        if (mWord[k] < b) {
          continue;
        }
      }
      mWord[pos] = b;
      search(pos + 1, b == blocks ? blocks + 1 : blocks);
    }
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    if (mWord.length != n) {
      mWord = new int[n];
      mLabels = new int[n];
      mCounts.clear();
      search(0, 0);
    }
    final int[] sizes = p.clone();
    Arrays.sort(sizes);
    return mCounts.get(Arrays.toString(sizes));
  }
}
