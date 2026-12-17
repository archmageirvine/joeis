package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Distinct rectangular arrays of minima over closed neighborhoods.
 * @author Gregory Morse
 */
public class NeighborhoodMinima extends UpperLeftTriangle {

  private final int mMax;
  private final boolean mVertical;
  private final boolean mDiagonal;
  private final boolean mAntidiagonal;

  /**
   * Horizontal neighbors and the center itself are always included.
   * @param max largest input value
   * @param vertical include vertical neighbors
   * @param diagonal include diagonal neighbors
   * @param antidiagonal include antidiagonal neighbors
   */
  public NeighborhoodMinima(final int max, final boolean vertical, final boolean diagonal, final boolean antidiagonal) {
    super(1);
    hasRAM(true);
    mMax = max;
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
  }

  // A node describes a set of suffixes, partitioned by their first value.
  // Null denotes the empty set; the leaf contains the empty suffix.
  private static final class Node {
    private final Node[] mChildren;
    private Z mCount;

    private Node(final Node[] children) {
      mChildren = children;
    }

    private Z count() {
      if (mCount == null) {
        mCount = mChildren.length == 0 ? Z.ONE : Z.ZERO;
        for (final Node child : mChildren) {
          if (child != null) {
            mCount = mCount.add(child.count());
          }
        }
      }
      return mCount;
    }
  }

  private final class Diagram {
    private final Map<List<Node>, Node> mNodes = new HashMap<>();
    private final Map<List<Node>, Node> mUnions = new HashMap<>();
    private final Map<Node, Node> mImages = new IdentityHashMap<>();

    private Node node(final Node[] children) {
      return mNodes.computeIfAbsent(Arrays.asList(children), k -> new Node(children));
    }

    private Node union(final Node a, final Node b) {
      if (a == null || a == b) {
        return b;
      }
      if (b == null) {
        return a;
      }
      final List<Node> key = List.of(a, b);
      final Node known = mUnions.get(key);
      if (known != null) {
        return known;
      }
      final Node[] children = new Node[mMax + 1];
      for (int j = 0; j <= mMax; ++j) {
        children[j] = union(a.mChildren[j], b.mChildren[j]);
      }
      final Node result = node(children);
      mUnions.put(key, result);
      return result;
    }

    // One source of value v lowers all marked coordinates simultaneously.
    // The mask is determined by the depth for this fixed source.
    private Node lower(final Node a, final long mask, final int v) {
      if (a == null || mask == 0) {
        return a;
      }
      final Node known = mImages.get(a);
      if (known != null) {
        return known;
      }
      final Node[] children = new Node[mMax + 1];
      for (int j = 0; j <= mMax; ++j) {
        final int k = (mask & 1) == 0 ? j : Math.min(j, v);
        children[k] = union(children[k], lower(a.mChildren[j], mask >>> 1, v));
      }
      final Node result = node(children);
      mImages.put(a, result);
      return result;
    }

    private Z count(final long[][] masks) {
      Node root = new Node(new Node[0]);
      for (int i = masks.length - 1; i >= 0; --i) {
        final Node[] children = new Node[mMax + 1];
        children[mMax] = root;
        root = node(children);
        for (final long mask : masks[i]) {
          if (mask != 0) {
            final Node original = root;
            for (int v = 0; v < mMax; ++v) {
              mImages.clear();
              root = union(root, lower(original, mask, v));
            }
            mUnions.clear();
          }
        }
      }
      return root.count();
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int[] index = new int[n * k];
    if (!mVertical && !mDiagonal && k <= 2 * n) {
      // Both horizontal and antidiagonal moves change 2r+c by one.
      int pos = 0;
      for (int t = 0; t < 2 * n + k; ++t) {
        for (int r = Math.min(t / 2, n - 1); r >= 0 && t - 2 * r < k; --r) {
          index[r * k + t - 2 * r] = pos++;
        }
      }
    } else {
      for (int i = 0; i < index.length; ++i) {
        index[i] = n >= k ? i : (i % k) * n + i / k;
      }
    }
    // Introduce each source as soon as its entire neighborhood is present.
    final long[][] masks = new long[index.length][9];
    for (int i = 0; i < index.length; ++i) {
      final int[] cells = new int[9];
      int size = 0;
      int first = index[i];
      for (int dr = -1; dr <= 1; ++dr) {
        for (int dc = -1; dc <= 1; ++dc) {
          final int r = i / k + dr;
          final int c = i % k + dc;
          if (r >= 0 && r < n && c >= 0 && c < k && (dr == 0 || (dc == 0 && mVertical) || (dr == dc && mDiagonal) || (dr == -dc && mAntidiagonal))) {
            final int cell = index[r * k + c];
            cells[size++] = cell;
            first = Math.min(first, cell);
          }
        }
      }
      int slot = 0;
      while (masks[first][slot] != 0) {
        ++slot;
      }
      for (int j = 0; j < size; ++j) {
        final int distance = cells[j] - first;
        if (distance >= Long.SIZE) {
          throw new UnsupportedOperationException();
        }
        masks[first][slot] |= 1L << distance;
      }
    }
    return new Diagram().count(masks);
  }
}
