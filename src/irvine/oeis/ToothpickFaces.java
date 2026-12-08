package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Bounded faces of the connected second-kind diagonal toothpick graph.
 * @author Gregory Morse
 */
final class ToothpickFaces {

  private final Map<Long, Integer> mGraph = new HashMap<>();
  private final Set<String> mSeenShapes = new HashSet<>();
  private long mEdges = 0;

  void add(final long p, final long q) {
    final int d = BranchingToothpickSequence.squareDirection(p, q);
    mGraph.merge(p, 1 << d, (a, b) -> a | b);
    mGraph.merge(q, 1 << ((d + 4) & 7), (a, b) -> a | b);
    ++mEdges;
  }

  long bounded() {
    return 1 + mEdges - mGraph.size();
  }

  private static String key(final List<Long> vertices, final List<Integer> dirs) {
    final List<Long> corners = new ArrayList<>();
    for (int k = 0; k < dirs.size(); ++k) {
      if (!dirs.get(k).equals(dirs.get((k + dirs.size() - 1) % dirs.size()))) {
        corners.add(vertices.get(k));
      }
    }
    if (corners.size() < 3) {
      return null;
    }
    final int[] dx = new int[corners.size()];
    final int[] dy = new int[corners.size()];
    for (int k = 0; k < corners.size(); ++k) {
      final long p = corners.get(k);
      final long q = corners.get((k + 1) % corners.size());
      dx[k] = ToothpickLattice.x(q) - ToothpickLattice.x(p);
      dy[k] = ToothpickLattice.y(q) - ToothpickLattice.y(p);
    }
    String best = null;
    // Rotate, but do not reflect: enantiomorphic polygons are distinct.
    for (int r = 0; r < 4; ++r) {
      for (int j = 0; j < corners.size(); ++j) {
        final StringBuilder sb = new StringBuilder();
        for (int k = 0; k < corners.size(); ++k) {
          final int i = (j + k) % corners.size();
          sb.append(dx[i]).append(',').append(dy[i]).append(';');
        }
        final String s = sb.toString();
        if (best == null || s.compareTo(best) < 0) {
          best = s;
        }
      }
      for (int k = 0; k < corners.size(); ++k) {
        final int x = dx[k];
        dx[k] = -dy[k];
        dy[k] = x;
      }
    }
    return best;
  }

  private String walk(final Map<Long, Integer> seen, final long start, final int first) {
    final List<Long> vertices = new ArrayList<>();
    final List<Integer> dirs = new ArrayList<>();
    final Map<Long, Integer> darts = new HashMap<>();
    long p = start;
    int d = first;
    long area = 0;
    do {
      final int mask = 1 << d;
      vertices.add(p);
      dirs.add(d);
      seen.merge(p, mask, (a, b) -> a | b);
      darts.merge(p, mask, (a, b) -> a | b);
      final long q = BranchingToothpickSequence.squareEdge(p, d);
      area += (long) ToothpickLattice.x(p) * ToothpickLattice.y(q) - (long) ToothpickLattice.y(p) * ToothpickLattice.x(q);
      d = (d + 4) & 7;
      final int adjacent = mGraph.get(q);
      do {
        d = (d + 7) & 7;
      } while ((adjacent & (1 << d)) == 0);
      p = q;
    } while (p != start || d != first);
    if (area <= 0) {
      return null;
    }
    final List<Long> ring = new ArrayList<>();
    final List<Integer> headings = new ArrayList<>();
    for (int k = 0; k < vertices.size(); ++k) {
      final int reverse = (dirs.get(k) + 4) & 7;
      final long q = vertices.get((k + 1) % vertices.size());
      // The two sides of an internal spur belong to the same face and
      // do not contribute to its polygonal perimeter.
      if ((darts.get(q) & (1 << reverse)) == 0) {
        ring.add(vertices.get(k));
        headings.add(dirs.get(k));
      }
    }
    if (new HashSet<>(ring).size() != ring.size()) {
      return null;
    }
    for (int k = 0; k < ring.size(); ++k) {
      if (BranchingToothpickSequence.squareEdge(ring.get(k), headings.get(k)) != ring.get((k + 1) % ring.size())) {
        return null;
      }
    }
    return key(ring, headings);
  }

  Set<String> shapes() {
    final Set<String> distinct = new HashSet<>();
    final Map<Long, Integer> seen = new HashMap<>();
    for (final Map.Entry<Long, Integer> e : mGraph.entrySet()) {
      final long p = e.getKey();
      for (int d = 0; d < 8; ++d) {
        if ((e.getValue() & ~seen.getOrDefault(p, 0) & (1 << d)) != 0) {
          final String s = walk(seen, p, d);
          if (s != null) {
            distinct.add(s);
          }
        }
      }
    }
    return distinct;
  }

  boolean discovered() {
    return mSeenShapes.addAll(shapes());
  }
}
