package irvine.oeis.a057;

import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A057410 Number of staircase polygons of perimeter 2n with one (staircase polygon) hole on square lattice (not allowing rotations).
 * @author Gregory Morse
 */
public class A057410 extends AbstractSequence {

  private final Map<IntBuffer, Z> mCache = new HashMap<>();
  private final boolean mArea;
  private final int mHoles;
  private int mN;

  protected A057410(final int offset, final int holes, final boolean area) {
    super(offset);
    mN = offset - 1;
    mHoles = holes;
    mArea = area;
  }

  /** Construct the sequence. */
  public A057410() {
    this(8, 1, false);
  }

  // Sweep diagonals of constant x+y. The gaps between consecutive paths
  // alternate between filled intervals and holes. Reflection reverses them.
  private Z count(final int n, final int holes, final int[] gaps, final int len) {
    if (len == 1 && gaps[0] == 0) {
      return n == 0 && holes == 0 ? Z.ONE : Z.ZERO;
    }
    // The outer width and each hole width decrease by at most one per
    // diagonal. Each new hole needs at least two steps.
    int bound = 2 * holes;
    int area = 0;
    int cmp = 0;
    int paths = (len + 1) / 2;
    for (int k = 0; k < len; ++k) {
      if ((k & 1) == 0) {
        area += gaps[k];
        bound += gaps[k];
      } else {
        bound += 2 * gaps[k];
        if (gaps[k] == 0) {
          --paths;
        }
      }
      if (cmp == 0) {
        cmp = gaps[k] - gaps[len - k - 1];
      }
    }
    if (bound > n) {
      return Z.ZERO;
    }
    final int[] key = new int[len + 2];
    for (int k = 0; k < len; ++k) {
      key[k] = gaps[cmp > 0 ? len - k - 1 : k];
    }
    key[len] = holes;
    key[len + 1] = n;
    final IntBuffer state = IntBuffer.wrap(key);
    final Z cached = mCache.get(state);
    if (cached != null) {
      return cached;
    }
    final Z sum = split(n - (mArea ? area : paths), holes, key, len, 0);
    mCache.put(state, sum);
    return sum;
  }

  // Start new holes at distinct interior vertices, in increasing order.
  private Z split(final int n, final int holes, final int[] gaps, final int len, final int start) {
    // A just-closed hole leaves a forbidden vertex for this split only.
    final int[] g0 = new int[len];
    int size = 0;
    for (int k = 0; k < len; ++k) {
      if (gaps[k] == 0) {
        g0[size - 1] += gaps[++k];
      } else {
        g0[size++] = Math.max(0, gaps[k]);
      }
    }
    final int[] next = new int[size];
    Z sum = move(n, holes, g0, size, next, 0, 0, 0).add(move(n, holes, g0, size, next, 0, 0, 1));
    if (holes > 0) {
      for (int k = start; k < len; k += 2) {
        final int[] g = new int[len + 2];
        System.arraycopy(gaps, 0, g, 0, k);
        System.arraycopy(gaps, k + 1, g, k + 3, len - k - 1);
        for (int j = 1; j < gaps[k]; ++j) {
          g[k] = j;
          g[k + 1] = -1;
          g[k + 2] = gaps[k] - j;
          sum = sum.add(split(mArea ? n : n - 1, holes - 1, g, len + 2, k + 2));
        }
      }
    }
    return sum;
  }

  // Each path stays or moves right. Merge filled intervals when the
  // intervening hole closes. A new hole must open on its first step.
  private Z move(final int n, final int holes, final int[] gaps, final int len, final int[] next, final int k, final int pos, final int left) {
    if (k == len) {
      return count(n, holes, next, pos);
    }
    Z sum = Z.ZERO;
    for (int right = 0; right <= 1; ++right) {
      final int w = gaps[k] + right - left;
      if (w > 0 || len == 1 || (holes > 0 && w == 0 && (k & 1) != 0 && gaps[k] > 0)) {
        next[pos] = w;
        sum = sum.add(move(n, holes, gaps, len, next, k + 1, pos + 1, right));
      } else if (w == 0 && (k & 1) != 0 && gaps[k] > 0) {
        final int saved = next[pos - 1];
        for (int end = 0; end <= 1; ++end) {
          next[pos - 1] = saved + gaps[k + 1] + end;
          sum = sum.add(move(n, holes, gaps, len, next, k + 2, pos, end));
        }
        next[pos - 1] = saved;
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN - (mArea ? 0 : 1), mHoles, new int[] {1}, 1);
  }
}
