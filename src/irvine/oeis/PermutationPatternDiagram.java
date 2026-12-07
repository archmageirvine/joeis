package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.util.array.DynamicIntArray;

/**
 * A multiway decision diagram of the right-to-left rotation encoding.
 * Level j chooses the rank of the last of j remaining values. Equal
 * branches are merged, and a node is skipped if its choice is irrelevant.
 * See Clisby et al., Electronic J. Combin. 29 (2022), #P3.14, section 2.1.
 * @author Gregory Morse
 */
final class PermutationPatternDiagram {

  private static int mix(long key) {
    key ^= key >>> 32;
    key *= 0xd6e8feb86659fd93L;
    key ^= key >>> 32;
    return (int) key;
  }

  private static final class Memo {
    private final long[] mKeys;
    private final int[] mValues;

    Memo(final int bits) {
      mKeys = new long[1 << bits];
      mValues = new int[mKeys.length];
    }

    int get(final long key) {
      final int k = mix(key) & (mKeys.length - 1);
      return mKeys[k] == key ? mValues[k] : -1;
    }

    void put(final long key, final int value) {
      final int k = mix(key) & (mKeys.length - 1);
      mKeys[k] = key;
      mValues[k] = value;
    }
  }

  static int[] ranks(final String pattern) {
    if (pattern.isEmpty() || pattern.length() > 9) {
      throw new IllegalArgumentException("Expected 1 to 9 ranks");
    }
    final int[] ranks = pattern.chars().map(c -> c - '1').toArray();
    int seen = 0;
    for (final int rank : ranks) {
      if (rank < 0 || rank >= ranks.length || (seen & (1 << rank)) != 0) {
        throw new IllegalArgumentException("Ranks must form a permutation");
      }
      seen |= 1 << rank;
    }
    return ranks;
  }

  private final int mN;
  private final int[] mPattern;
  private final int mAdjacent;
  private final int mBarred;
  private final int mVisible;
  private final int[] mCombination;
  private final int[][] mWork;
  private final int[][] mRanks;
  private final boolean[][] mConstrained;
  private final Z[] mFactorial;
  private final DynamicIntArray mArcs = new DynamicIntArray();
  private final Memo mUnion;
  private final Memo mChain;
  private final Memo mDifference;
  private int mNextArc;
  private int[] mUnique = new int[512];
  private int[] mStarts = new int[256];
  private int[] mHashes = new int[256];
  private int[] mLevels = new int[256];
  private int mNodes = 2;
  private Z[] mCounts;

  PermutationPatternDiagram(final int n, final int[] pattern, final int adjacent, final int barred) {
    mN = n;
    mPattern = pattern;
    mAdjacent = adjacent;
    mBarred = barred;
    int visible = (1 << pattern.length) - 1;
    for (int j = 0; j < pattern.length; ++j) {
      if ((barred & (1 << j)) != 0) {
        visible &= ~(1 << pattern[j]);
      }
    }
    mVisible = visible;
    mCombination = new int[pattern.length];
    mUnion = new Memo(Math.min(20, n + 4));
    mChain = new Memo(Math.min(15, n + 4));
    mDifference = barred == 0 ? null : new Memo(Math.min(19, n + 4));
    mWork = new int[n + 1][];
    mRanks = new int[n + 1][pattern.length];
    mConstrained = new boolean[n + 1][];
    mFactorial = new Z[n + 1];
    mFactorial[0] = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      mWork[j] = new int[j];
      mConstrained[j] = new boolean[j];
      mFactorial[j] = mFactorial[j - 1].multiply(j);
    }
  }

  private int arc(final int node, final int position) {
    return mArcs.get(mStarts[node] + position);
  }

  private void rehash() {
    mUnique = new int[2 * mUnique.length];
    final int mask = mUnique.length - 1;
    for (int v = 2; v < mNodes; ++v) {
      int at = mHashes[v] & mask;
      while (mUnique[at] != 0) {
        at = (at + 1) & mask;
      }
      mUnique[at] = v;
    }
  }

  private boolean matches(final int node, final int[] children) {
    if (mLevels[node] != children.length) {
      return false;
    }
    for (int k = 0; k < children.length; ++k) {
      if (arc(node, k) != children[k]) {
        return false;
      }
    }
    return true;
  }

  private int intern(final int level) {
    final int[] children = mWork[level];
    int hash = level + 29;
    int diff = 0;
    for (final int child : children) {
      hash = 31 * hash + child;
      diff |= child ^ children[0];
    }
    if (diff == 0) {
      return children[0];
    }
    hash = mix(hash);
    if (3L * mNodes >= 2L * mUnique.length) {
      rehash();
    }
    final int mask = mUnique.length - 1;
    int at = hash & mask;
    while (mUnique[at] != 0) {
      final int v = mUnique[at];
      if (mHashes[v] == hash && matches(v, children)) {
        return v;
      }
      at = (at + 1) & mask;
    }
    final int u = mNodes++;
    if (u == mStarts.length) {
      mStarts = Arrays.copyOf(mStarts, 2 * u);
      mHashes = Arrays.copyOf(mHashes, 2 * u);
      mLevels = Arrays.copyOf(mLevels, 2 * u);
    }
    mStarts[u] = mNextArc;
    mHashes[u] = hash;
    mLevels[u] = level;
    mUnique[at] = u;
    for (final int child : children) {
      mArcs.set(mNextArc++, child);
    }
    return u;
  }

  // Encode the chain of selected values constrained to appear in the
  // pattern's order. Only unconstrained values and the last chain value
  // are eligible to occupy the current final position.
  private int chain(final int n, final int length, final int adjacent, final boolean forced) {
    if (length == 0 || (length == 1 && !forced)) {
      return 1;
    }
    final int[] ranks = mRanks[n];
    long key = 0;
    if (n <= 31) {
      key = ((long) n << 56) | ((long) adjacent << 45) | (forced ? 1L << 54 : 0);
      for (int j = 0; j < length; ++j) {
        key |= (long) (ranks[j] + 1) << (5 * j);
      }
      final int cached = mChain.get(key);
      if (cached >= 0) {
        return cached;
      }
    }
    final int last = ranks[length - 1];
    final boolean[] constrained = mConstrained[n];
    Arrays.fill(constrained, false);
    for (int j = 0; j < length - 1; ++j) {
      constrained[ranks[j]] = true;
    }
    final int[] remainingRanks = mRanks[n - 1];
    final int[] children = mWork[n];
    for (int k = 0; k < n; ++k) {
      if (constrained[k] || (forced && k != last)) {
        children[k] = 0;
      } else {
        final int remaining = length - (k == last ? 1 : 0);
        for (int j = 0; j < remaining; ++j) {
          final int r = ranks[j];
          remainingRanks[j] = r > k ? r - 1 : r;
        }
        if (k == last && length > 1) {
          final int join = 1 << (length - 2);
          children[k] = chain(n - 1, remaining, adjacent & (join - 1), (adjacent & join) != 0);
        } else {
          children[k] = chain(n - 1, remaining, adjacent, false);
        }
      }
    }
    final int result = intern(n);
    if (key != 0) {
      mChain.put(key, result);
    }
    return result;
  }

  private int combine(final int a, final int b, final boolean difference) {
    final Memo memo;
    final long key;
    if (difference) {
      if (a == 0 || b == 1 || a == b) {
        return 0;
      }
      if (b == 0) {
        return a;
      }
      memo = mDifference;
      key = ((long) a << 32) | b;
    } else {
      if (a == b || b == 0 || a == 1) {
        return a;
      }
      if (b == 1 || a == 0) {
        return b;
      }
      memo = mUnion;
      key = ((long) Math.min(a, b) << 32) | Math.max(a, b);
    }
    final int cached = memo.get(key);
    if (cached >= 0) {
      return cached;
    }
    final int level = Math.max(mLevels[a], mLevels[b]);
    final int[] children = mWork[level];
    for (int k = 0; k < level; ++k) {
      children[k] = combine(mLevels[a] == level ? arc(a, k) : a, mLevels[b] == level ? arc(b, k) : b, difference);
    }
    final int result = intern(level);
    memo.put(key, result);
    return result;
  }

  private int witness() {
    for (int j = 0; j < mPattern.length; ++j) {
      mRanks[mN][j] = mCombination[mPattern[j]];
    }
    return chain(mN, mPattern.length, mAdjacent, false);
  }

  private int join(final int[] nodes) {
    if (nodes.length == 0) {
      return 0;
    }
    for (int width = nodes.length; width > 1; width = (width + 1) / 2) {
      for (int j = 0; j < width / 2; ++j) {
        nodes[j] = combine(nodes[2 * j], nodes[2 * j + 1], false);
      }
      if ((width & 1) != 0) {
        nodes[width / 2] = nodes[width - 1];
      }
    }
    return nodes[0];
  }

  // Once the unbarred values are fixed, enumerate all possible
  // assignments to the barred ranks that can extend that occurrence.
  private int extensions(final int rank, final int lo) {
    if (rank == mPattern.length) {
      return witness();
    }
    if ((mVisible & (1 << rank)) != 0) {
      return mCombination[rank] < lo ? 0 : extensions(rank + 1, mCombination[rank] + 1);
    }
    int last = mN - (mPattern.length - rank);
    for (int r = rank + 1; r < mPattern.length; ++r) {
      if ((mVisible & (1 << r)) != 0) {
        last = Math.min(last, mCombination[r] - (r - rank));
        break;
      }
    }
    if (last < lo) {
      return 0;
    }
    final int[] nodes = new int[last - lo + 1];
    for (int k = lo; k <= last; ++k) {
      mCombination[rank] = k;
      nodes[k - lo] = extensions(rank + 1, k + 1);
    }
    return join(nodes);
  }

  private int unextended(final int rank, final int lo) {
    if (rank == mPattern.length) {
      int length = 0;
      for (int j = 0; j < mPattern.length; ++j) {
        if ((mBarred & (1 << j)) == 0) {
          mRanks[mN][length++] = mCombination[mPattern[j]];
        }
      }
      final int visible = chain(mN, length, 0, false);
      return combine(visible, extensions(0, 0), true);
    }
    if ((mVisible & (1 << rank)) == 0) {
      return unextended(rank + 1, lo);
    }
    final int last = mN - Integer.bitCount(mVisible >>> rank);
    if (last < lo) {
      return 0;
    }
    final int[] nodes = new int[last - lo + 1];
    for (int k = lo; k <= last; ++k) {
      mCombination[rank] = k;
      nodes[k - lo] = unextended(rank + 1, k + 1);
    }
    return join(nodes);
  }

  private int build(final int position, final int lo) {
    if (position == mCombination.length) {
      return witness();
    }
    final int last = mN - (mCombination.length - position);
    final int[] nodes = new int[last - lo + 1];
    for (int k = lo; k <= last; ++k) {
      mCombination[position] = k;
      nodes[k - lo] = build(position + 1, k + 1);
    }
    return join(nodes);
  }

  private Z count(final int node, final int n) {
    if (node == 0) {
      return Z.ZERO;
    }
    if (node == 1) {
      return mFactorial[n];
    }
    final int level = mLevels[node];
    if (mCounts[node] == null) {
      Z total = Z.ZERO;
      for (int k = 0; k < level; ++k) {
        total = total.add(count(arc(node, k), level - 1));
      }
      mCounts[node] = total;
    }
    return n == level ? mCounts[node] : mCounts[node].multiply(mFactorial[n].divide(mFactorial[level]));
  }

  Z count(final boolean avoiding) {
    final int root;
    if (mBarred == 0) {
      root = mN < mPattern.length ? 0 : build(0, 0);
    } else {
      root = unextended(0, 0);
    }
    mCounts = new Z[mNodes];
    final Z containing = count(root, mN);
    return avoiding ? mFactorial[mN].subtract(containing) : containing;
  }
}
