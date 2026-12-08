package irvine.math.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Lift one image by splitting vertices into fibers and choosing a
 * partial matching over each edge. Local port injectivity is exactly
 * the matching condition.
 */
final class ProjectedPolyformCore {
  private final int mImageSize;
  private final int mSize;
  private final int mQ;
  private final int[] mEdges;
  private final Set<Long> mFaces;
  private final List<int[]> mGroup;
  private final int[] mCopies;
  private final int[] mOffsets;
  private final int[] mLabels;
  private final int[] mChosen;
  private final long[] mAdj;

  ProjectedPolyformCore(final int imageSize, final int size, final int q, final int[] edges,
                       final Set<Long> faces, final List<int[]> group) {
    mImageSize = imageSize;
    mSize = size;
    mQ = q;
    mEdges = edges;
    mFaces = faces;
    mGroup = group;
    mCopies = new int[imageSize];
    mOffsets = new int[imageSize + 1];
    mLabels = new int[size];
    mChosen = new int[size];
    mAdj = new long[size];
    Arrays.fill(mCopies, 1);
  }

  // The allowed label changes cover the image stabilizer and permutations
  // of copies over the same vertex. Count just the least labeled lift.
  private void maps(final int[] imageMap, final int j, final long used, final int[] map, final List<int[]> out) {
    if (j == mSize) {
      out.add(map.clone());
      return;
    }
    final int image = imageMap[mLabels[j]];
    for (int v = mOffsets[image]; v < mOffsets[image + 1]; ++v) {
      if ((used & 1L << v) == 0) {
        map[j] = v;
        maps(imageMap, j + 1, used | 1L << v, map, out);
      }
    }
  }

  private void match(final int u, final int last, final int start, final int end, final long used,
                     final int[] chosen, final int size, final List<int[]> list) {
    if (u == last) {
      list.add(Arrays.copyOf(chosen, size));
      return;
    }
    match(u + 1, last, start, end, used, chosen, size, list);
    for (int v = start; v < end; ++v) {
      if ((used & 1L << v) == 0) {
        chosen[size] = u * mSize + v;
        match(u + 1, last, start, end, used | 1L << v, chosen, size + 1, list);
      }
    }
  }

  private long reach(final long seed, final long allowed) {
    long used = seed;
    long todo = seed;
    while (todo != 0) {
      final int v = Long.numberOfTrailingZeros(todo);
      final long extra = mAdj[v] & allowed & ~used;
      used |= extra;
      todo = (todo & (todo - 1)) | extra;
    }
    return used;
  }

  private int cycleSize() {
    long remain = (1L << mSize) - 1;
    while (true) {
      long keep = 0;
      for (long r = remain; r != 0; r &= r - 1) {
        final int j = Long.numberOfTrailingZeros(r);
        if (Long.bitCount(mAdj[j] & remain) > 1) {
          keep |= 1L << j;
        }
      }
      if (keep == remain) {
        return Long.bitCount(remain);
      }
      remain = keep;
    }
  }

  private Set<Long> marks() {
    final Set<Long> marks = new HashSet<>();
    for (final long face : mFaces) {
      long domain = 0;
      for (int j = 0; j < mSize; ++j) {
        if ((face & 1L << mLabels[j]) != 0) {
          domain |= 1L << j;
        }
      }
      while (domain != 0) {
        final long component = reach(Long.lowestOneBit(domain), domain);
        if (Long.bitCount(component) >= mQ) {
          marks.add(component);
        }
        domain ^= component;
      }
    }
    return marks;
  }

  private long weight(final int k, final List<int[]> maps) {
    Arrays.fill(mAdj, 0);
    for (int j = 0; j < k; ++j) {
      final int a = mChosen[j] / mSize;
      final int b = mChosen[j] % mSize;
      mAdj[a] |= 1L << b;
      mAdj[b] |= 1L << a;
    }
    if (Long.bitCount(reach(1, (1L << mSize) - 1)) != mSize || k == mSize && cycleSize() != mQ) {
      return 0;
    }
    final Set<Long> marks = k == mSize ? null : marks();
    if (marks != null && marks.size() == 1) {
      return 0;
    }
    if (maps.size() == 1) {
      return marks == null ? -1 : marks.size() - 1L;
    }
    final int[] es = Arrays.copyOf(mChosen, k);
    Arrays.sort(es);
    final int[] trial = new int[k];
    final List<int[]> stabilizer = new ArrayList<>();
    for (final int[] map : maps) {
      for (int j = 0; j < k; ++j) {
        final int a = map[es[j] / mSize];
        final int b = map[es[j] % mSize];
        trial[j] = Math.min(a, b) * mSize + Math.max(a, b);
      }
      Arrays.sort(trial);
      final int relation = Arrays.compare(trial, es);
      if (relation < 0) {
        return 0;
      }
      if (relation == 0) {
        stabilizer.add(map);
      }
    }
    if (marks == null) {
      return -1;
    }
    long count = -1;
    while (!marks.isEmpty()) {
      final long mask = marks.iterator().next();
      marks.remove(mask);
      ++count;
      for (final int[] map : stabilizer) {
        long image = 0;
        for (long r = mask; r != 0; r &= r - 1) {
          image |= 1L << map[Long.numberOfTrailingZeros(r)];
        }
        marks.remove(image);
      }
    }
    return count;
  }

  private long assemble(final int j, final int k, final List<List<int[]>> options,
                        final int[] remaining, final List<int[]> maps) {
    if (j == options.size()) {
      return weight(k, maps);
    }
    long total = 0;
    for (final int[] add : options.get(j)) {
      final int next = k + add.length;
      if (next <= mSize) {
        if (next + remaining[j + 1] < mSize - 1) {
          break;
        }
        System.arraycopy(add, 0, mChosen, k, add.length);
        total += assemble(j + 1, next, options, remaining, maps);
      }
    }
    return total;
  }

  private long census() {
    // All vertices must be used. The sum of matching capacities also
    // has to accommodate at least the edges of a spanning tree.
    int capacity = 0;
    final int[] degreeCapacity = new int[mImageSize];
    for (final int edge : mEdges) {
      final int a = edge / mImageSize;
      final int b = edge % mImageSize;
      final int limit = Math.min(mCopies[a], mCopies[b]);
      capacity += limit;
      degreeCapacity[a] += limit;
      degreeCapacity[b] += limit;
    }
    if (capacity < mSize - 1) {
      return 0;
    }
    for (int j = 0; j < mImageSize; ++j) {
      if (degreeCapacity[j] < mCopies[j]) {
        return 0;
      }
    }
    final List<int[]> equal = new ArrayList<>();
    for (final int[] perm : mGroup) {
      int relation = 0;
      for (int j = 0; j < mImageSize && relation == 0; ++j) {
        relation = Integer.compare(mCopies[perm[j]], mCopies[j]);
      }
      if (relation < 0) {
        return 0;
      }
      if (relation == 0) {
        equal.add(perm);
      }
    }
    for (int j = 0; j < mImageSize; ++j) {
      mOffsets[j + 1] = mOffsets[j] + mCopies[j];
      Arrays.fill(mLabels, mOffsets[j], mOffsets[j + 1], j);
    }
    final List<int[]> maps = new ArrayList<>();
    for (final int[] perm : equal) {
      maps(perm, 0, 0, new int[mSize], maps);
    }
    final List<List<int[]>> options = new ArrayList<>();
    final int[] remaining = new int[mEdges.length + 1];
    for (final int edge : mEdges) {
      final int a = edge / mImageSize;
      final int b = edge % mImageSize;
      final List<int[]> list = new ArrayList<>();
      match(mOffsets[a], mOffsets[a + 1], mOffsets[b], mOffsets[b + 1], 0,
        new int[Math.min(mCopies[a], mCopies[b])], 0, list);
      list.sort(Comparator.comparingInt((int[] x) -> x.length).reversed());
      options.add(list);
    }
    for (int j = mEdges.length - 1; j >= 0; --j) {
      remaining[j] = remaining[j + 1] + options.get(j).get(0).length;
    }
    return assemble(0, 0, options, remaining, maps);
  }

  private long split(final int left, final int start) {
    if (left == 0) {
      return census();
    }
    long total = 0;
    for (int j = start; j < mImageSize; ++j) {
      ++mCopies[j];
      total += split(left - 1, j);
      --mCopies[j];
    }
    return total;
  }

  long correction() {
    return (mImageSize == mSize ? 1 : 0) + split(mSize - mImageSize, 0);
  }
}
