package irvine.oeis.a067;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A067640 Table T(n,k) giving number of two-legged knot diagrams with n &gt;= 0 self-intersections and k &gt;= 0 tangencies, read by antidiagonals.
 * @author Gregory Morse
 */
public class A067640 extends Sequence0 {

  // Jacobsen and Zinn-Justin, arXiv:math-ph/0102015, Section 3.
  // The cycles of face give the cyclic order of exposed ends in each
  // region. Ends i and i^1 belong to one strand, with 0 active and 1
  // the exit. A new vertex replaces the active end by three ends.
  private final Map<String, Z> mCache = new HashMap<>();
  private final int mCrossings;
  private int mOrder = 0;
  private int mTangencies = 0;

  protected A067640(final int crossings) {
    mCrossings = crossings;
  }

  /** Construct the sequence. */
  public A067640() {
    this(-1);
  }

  // Relabel each new pair in order of discovery. Reject any sealed
  // component that cannot be reached from the active strand.
  private String key(final int[] face, final int c, final int t) {
    final int n = face.length;
    final int[] order = new int[n];
    final int[] label = new int[n];
    Arrays.fill(label, -1);
    order[1] = 1;
    label[0] = 0;
    label[1] = 1;
    final char[] word = new char[n + 2];
    word[n] = (char) c;
    word[n + 1] = (char) t;
    int size = 2;
    for (int i = 0; i < size; ++i) {
      final int j = face[order[i]];
      if (label[j] < 0) {
        label[j] = size;
        order[size++] = j;
        label[j ^ 1] = size;
        order[size++] = j ^ 1;
      }
      word[i] = (char) label[j];
    }
    return size == n ? new String(word) : null;
  }

  private int[] insert(final int[] face, final int position) {
    final int n = face.length;
    final int[] next = Arrays.copyOf(face, n + 2);
    final int first = position == 0 ? 0 : n;
    final int mid = position == 0 ? n : position == 1 ? 0 : n + 1;
    final int last = position == 2 ? 0 : n + 1;
    for (int i = 1; i < n; ++i) {
      if (face[i] == 0) {
        next[i] = first;
        break;
      }
    }
    next[first] = mid;
    next[mid] = last;
    next[last] = face[0];
    return next;
  }

  private int[] join(final int[] face, final int end) {
    // Join 0 to end, splitting the region into two. The other end
    // of that strand becomes active. Compact the remaining pairs.
    final int[] label = new int[face.length];
    label[1] = 1;
    int k = 2;
    for (int i = 2; i < face.length; ++i) {
      if (i != end && i != (end ^ 1)) {
        label[i] = k++;
      }
    }
    final int[] next = new int[k];
    for (int i = 1; i < face.length; ++i) {
      if (i != end) {
        final int j = face[i];
        next[label[i]] = label[j == 0 ? face[end] : j == end ? face[0] : j];
      }
    }
    return next;
  }

  private Z count(final int[] face, final int c, final int t) {
    if (face.length == 2 && c == 0 && t == 0) {
      return Z.ONE;
    }
    final String key = key(face, c, t);
    if (key == null) {
      return Z.ZERO;
    }
    final Z known = mCache.get(key);
    if (known != null) {
      return known;
    }
    Z sum = c > 0 ? count(insert(face, 1), c - 1, t) : Z.ZERO;
    if (t > 0) {
      sum = sum.add(count(insert(face, 0), c, t - 1)).add(count(insert(face, 2), c, t - 1));
    }
    // Both resulting regions must contain an even number of ends.
    for (int j = face[0]; ; j = face[face[j]]) {
      if (j != 1) {
        sum = sum.add(count(join(face, j), c, t));
      }
      if (face[j] == 0) {
        break;
      }
    }
    mCache.put(key, sum);
    return sum;
  }

  @Override
  public Z next() {
    if (mCrossings < 0 && mTangencies > mOrder) {
      ++mOrder;
      mTangencies = 0;
    }
    final int c = mCrossings < 0 ? mOrder - mTangencies : mCrossings;
    return count(new int[] {1, 0}, c, mTangencies++);
  }
}
