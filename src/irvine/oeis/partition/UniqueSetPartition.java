package irvine.oeis.partition;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Permutation;

/**
 * Partitions into distinct nonempty sets, stopping the search at a second solution.
 * @author Gregory Morse
 */
public class UniqueSetPartition extends Sequence0 {

  private final boolean mNormal;
  private final boolean mDistinctSums;
  private final Map<String, Boolean> mCache = new HashMap<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param normal use compositions of n as multiplicities instead of partitions of n as parts
   * @param distinctSums require the sets to have distinct sums
   */
  protected UniqueSetPartition(final boolean normal, final boolean distinctSums) {
    mNormal = normal;
    mDistinctSums = distinctSums;
  }

  private static final class Search {
    private final int[] mParts;
    private final Z[] mSets;
    private final long[] mSums;
    private int mCount;

    private Search(final int[] parts, final boolean distinctSums) {
      mParts = parts;
      mSets = new Z[parts.length];
      Arrays.fill(mSets, Z.ZERO);
      mSums = distinctSums ? new long[parts.length] : null;
    }

    private boolean valid(final int size) {
      for (int i = 1; i < size; ++i) {
        for (int j = 0; j < i; ++j) {
          if (mSums == null ? mSets[i].equals(mSets[j]) : mSums[i] == mSums[j]) {
            return false;
          }
        }
      }
      return true;
    }

    private void search(final int pos, final int size, final int start) {
      if (pos == mParts.length) {
        if (valid(size)) {
          ++mCount;
        }
        return;
      }
      // Each remaining copy can distinguish at most one more block.
      if (start == 0) {
        int free = mParts.length - pos;
        for (int i = 1; i < size; ++i) {
          for (int j = 0; j < i; ++j) {
            if (mSets[i].equals(mSets[j])) {
              if (--free < 0) {
                return;
              }
              break;
            }
          }
        }
      }
      final int v = mParts[pos];
      final boolean repeat = pos + 1 < mParts.length && mParts[pos + 1] == v;
      // Use increasing block indices for repeated copies of one label.
      // Equal partial sets are interchangeable, even if they later split.
      outer:
      for (int i = start; i <= size && mCount < 2; ++i) {
        final Z old = mSets[i];
        for (int j = start; j < i; ++j) {
          if (mSets[j].equals(old)) {
            continue outer;
          }
        }
        mSets[i] = old.setBit(v);
        if (mSums != null) {
          mSums[i] += v;
        }
        search(pos + 1, Math.max(i + 1, size), repeat ? i + 1 : 0);
        if (mSums != null) {
          mSums[i] -= v;
        }
        mSets[i] = old;
      }
    }
  }

  private boolean unique(final int[] p) {
    final int[] freq;
    if (mNormal) {
      freq = p;
    } else {
      freq = new int[p[0]];
      for (final int i : p) {
        ++freq[i - 1];
      }
    }
    final int[] parts = new int[mNormal ? mN : p.length];
    final int max = Arrays.stream(freq).max().getAsInt();
    if (max == 1) {
      return parts.length == 1;
    }
    if (max > parts.length - max + 1) {
      return false;
    }
    int k = 0;
    for (int count = max; count > 0; --count) {
      for (int i = 0; i < freq.length; ++i) {
        if (freq[i] == count) {
          Arrays.fill(parts, k, k + count, i + 1);
          k += count;
        }
      }
    }
    if (!mDistinctSums) {
      // Only the multiplicities matter up to relabeling.
      final int[] signature = Arrays.stream(freq).filter(t -> t > 0).sorted().toArray();
      if (signature.length < 32 && max > (1L << (signature.length - 1))) {
        return false;
      }
      return mCache.computeIfAbsent(Arrays.toString(signature), key -> check(parts));
    }
    return check(parts);
  }

  private boolean check(final int[] parts) {
    final Search s = new Search(parts, mDistinctSums);
    s.search(0, 0, 0);
    return s.mCount == 1;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (!mNormal) {
      return IntegerPartition.count(mN, this::unique);
    }
    final IntegerPartition part = new IntegerPartition(mN);
    Z count = Z.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      final Permutation perm = new Permutation(p);
      int[] freq;
      while ((freq = perm.next()) != null) {
        if (unique(freq)) {
          count = count.add(1);
        }
      }
    }
    return count;
  }
}
