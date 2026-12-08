package irvine.math.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.graph.HyperbolicTiling.Tile;
import irvine.math.z.Z;

/**
 * Correct a marked tree and ring count at images having at least
 * two facial cycles. Requires every nonfacial circuit in the size
 * range to contain at least two complete faces on its vertex set.
 * @author Gregory Morse
 */
public final class HyperbolicCoreCorrection {
  private static final int LAST_PLACEMENT_CACHE_SIZE = 4096;
  private final HyperbolicTiling mTiling;
  private final int mP;
  private final int mQ;
  private final int mSize;
  private final int mStart;
  private final boolean mOriented;
  private final List<Map<PortCode, Shape>> mLayers = new ArrayList<>();
  private final List<Set<Set<Tile>>> mSeen = new ArrayList<>();
  private final Set<PortCode> mFinalCodes = new HashSet<>();
  private final Map<String, Long> mInjective = new HashMap<>();
  private Z mFinalCorrection = Z.ZERO;

  /**
   * Construct the census of exceptional images.
   * @param tiling exact coordinate graph
   * @param p number of sides per tile
   * @param q number of tiles around a vertex
   * @param size number of tiles, smaller than the width of a long mask
   * @param oriented true to distinguish mirror images
   */
  public HyperbolicCoreCorrection(final HyperbolicTiling tiling, final int p, final int q, final int size, final boolean oriented) {
    mTiling = tiling;
    mP = p;
    mQ = q;
    mSize = size;
    mStart = 2 * q - 2;
    mOriented = oriented;
    if (size >= Long.SIZE || size < mStart) {
      throw new IllegalArgumentException();
    }
    for (int s = mStart; s <= size; ++s) {
      mLayers.add(new HashMap<>());
      mSeen.add(new HashSet<>());
    }
  }

  private static final class Shape {
    private final Set<Tile> mTiles;
    private final int[] mEdges;
    private final Set<Long> mFaces;
    private final List<int[]> mGroup;

    private Shape(final Set<Tile> tiles, final int[] edges, final Set<Long> faces, final List<int[]> group) {
      mTiles = tiles;
      mEdges = edges;
      mFaces = faces;
      mGroup = group;
    }
  }

  private static final class PortCode {
    private final byte[] mCode;
    private final int mHash;

    private PortCode(final int[] code) {
      mCode = new byte[code.length];
      for (int j = 0; j < code.length; ++j) {
        mCode[j] = (byte) code[j];
      }
      mHash = Arrays.hashCode(mCode);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj == this || obj instanceof PortCode && Arrays.equals(mCode, ((PortCode) obj).mCode);
    }
  }

  private Set<Tile> face(final Tile start, final int port) {
    final Set<Tile> face = new HashSet<>();
    Tile previous = start;
    Tile current = mTiling.neighbors(start)[port];
    face.add(start);
    for (int k = 1; k < mQ; ++k) {
      face.add(current);
      final Tile[] ports = mTiling.neighbors(current);
      final int j = Arrays.asList(ports).indexOf(previous);
      previous = current;
      current = ports[(j + 1) % mP];
    }
    if (!current.equals(start) || face.size() != mQ) {
      throw new IllegalStateException();
    }
    return face;
  }

  private void join(final Tile t, final Set<Tile> first, final Set<Tile> path, final int turns) {
    for (int j = 0; j < mP; ++j) {
      final Set<Tile> other = face(t, j);
      if (!other.equals(first)) {
        other.addAll(path);
        if (other.size() <= mSize) {
          record(other);
        }
      }
    }
    if (turns > 0) {
      for (final Tile u : mTiling.neighbors(t)) {
        if (path.add(u)) {
          join(u, first, path, turns - 1);
          path.remove(u);
        }
      }
    }
  }

  private Set<Long> faces(final int[][] adj) {
    final Set<Long> result = new HashSet<>();
    for (int u = 0; u < adj.length; ++u) {
      for (int j = 0; j < mP; ++j) {
        if (adj[u][j] < 0 || adj[u][Math.floorMod(j - 1, mP)] < 0) {
          continue;
        }
        int t = u;
        int port = j;
        long mask = 1L << u;
        for (int k = 0; k < mQ; ++k) {
          final int v = adj[t][port];
          if (v < 0 || k + 1 != mQ && (mask & 1L << v) != 0) {
            t = -1;
            break;
          }
          mask |= 1L << v;
          port = (port(adj[v], t) + 1) % mP;
          t = v;
        }
        if (t == u) {
          result.add(mask);
        }
      }
    }
    return result;
  }

  private static int port(final int[] neighbors, final int target) {
    for (int j = 0; j < neighbors.length; ++j) {
      if (neighbors[j] == target) {
        return j;
      }
    }
    throw new IllegalStateException();
  }

  private int[] code(final int[][] adj, final int root, final int first, final int sign, final int[] order) {
    final int[] where = new int[adj.length];
    final int[] starts = new int[adj.length];
    final int[] out = new int[adj.length * mP];
    Arrays.fill(where, -1);
    order[0] = root;
    where[root] = 0;
    starts[0] = first;
    int size = 1;
    int at = 0;
    for (int i = 0; i < size; ++i) {
      final int u = order[i];
      for (int j = 0; j < mP; ++j) {
        final int v = adj[u][Math.floorMod(starts[i] + sign * j, mP)];
        if (v >= 0 && where[v] < 0) {
          order[size] = v;
          where[v] = size;
          starts[size++] = port(adj[v], u);
        }
        out[at++] = v < 0 ? -1 : where[v];
      }
    }
    return out;
  }

  // An injective tree or ring lift must retain every pendant-tree edge.
  // On stripping those edges only the action of the original stabilizer
  // on the remaining core matters. The inherited order need not be
  // canonical: equal cache keys always specify isomorphic data.
  private long injective(final int s, final int[] edges, final Set<Long> faces,
                         final List<int[]> group, final int[] order) {
    final long[] nbr = new long[s];
    for (final int e : edges) {
      final int a = e / s;
      final int b = e % s;
      nbr[a] |= 1L << b;
      nbr[b] |= 1L << a;
    }
    long core = (1L << s) - 1;
    while (true) {
      long keep = 0;
      for (long r = core; r != 0; r &= r - 1) {
        final int u = Long.numberOfTrailingZeros(r);
        if (Long.bitCount(nbr[u] & core) >= 2) {
          keep |= 1L << u;
        }
      }
      if (core == keep) {
        break;
      }
      core = keep;
    }
    int n = 0;
    final int[] reindex = new int[s];
    Arrays.fill(reindex, -1);
    for (final int t : order) {
      if ((core & 1L << t) != 0) {
        reindex[t] = n++;
      }
    }
    int k = 0;
    final int[] work = new int[edges.length];
    for (final int e : edges) {
      final int a = reindex[e / s];
      final int b = reindex[e % s];
      if (a >= 0 && b >= 0) {
        work[k++] = Math.min(a, b) * n + Math.max(a, b);
      }
    }
    final int[] stripped = Arrays.copyOf(work, k);
    Arrays.sort(stripped);
    final Set<Long> faceMasks = new HashSet<>();
    for (final long face : faces) {
      long mask = 0;
      for (long r = face; r != 0; r &= r - 1) {
        mask |= 1L << reindex[Long.numberOfTrailingZeros(r)];
      }
      faceMasks.add(mask);
    }
    final List<int[]> stabilizer = new ArrayList<>();
    final Set<String> permutations = new HashSet<>();
    for (final int[] map : group) {
      final int[] permutation = new int[n];
      for (int j = 0; j < s; ++j) {
        if (reindex[j] >= 0) {
          permutation[reindex[j]] = reindex[map[j]];
        }
      }
      if (permutations.add(Arrays.toString(permutation))) {
        stabilizer.add(permutation);
      }
    }
    final long[] sortedFaces = faceMasks.stream().mapToLong(Long::longValue).sorted().toArray();
    final String key = n + ":" + Arrays.toString(stripped) + Arrays.toString(sortedFaces)
      + String.join(";", permutations.stream().sorted().toArray(String[]::new));
    final int size = n;
    return mInjective.computeIfAbsent(key, k0 -> new ProjectedPolyformCore(size, size, mQ, stripped, faceMasks, stabilizer).correction());
  }

  private void record(final Set<Tile> tiles) {
    // Different growth orders often arrive at exactly the same placement.
    final int s = tiles.size();
    final Set<Set<Tile>> placements = mSeen.get(s - mStart);
    if (s == mSize && placements.size() >= LAST_PLACEMENT_CACHE_SIZE) {
      placements.clear();
    }
    if (!placements.add(tiles)) {
      return;
    }
    final List<Tile> order = new ArrayList<>(tiles);
    final Map<Tile, Integer> index = new HashMap<>();
    for (int j = 0; j < order.size(); ++j) {
      index.put(order.get(j), j);
    }
    final int[][] adj = new int[s][mP];
    final List<Integer> edges = new ArrayList<>();
    for (int u = 0; u < s; ++u) {
      final Tile[] neighbors = mTiling.neighbors(order.get(u));
      for (int j = 0; j < mP; ++j) {
        final int v = index.getOrDefault(neighbors[j], -1);
        adj[u][j] = v;
        if (v > u) {
          edges.add(u * s + v);
        }
      }
    }
    final Set<Long> faces = faces(adj);
    if (faces.size() < 2) {
      throw new IllegalStateException();
    }
    // Root at a shared edge when possible; otherwise at a shared
    // vertex, or any of the face vertices. These choices are invariant.
    final long[] shared = new long[s];
    long intersect = 0;
    long united = 0;
    boolean sharedEdge = false;
    for (final long a : faces) {
      united |= a;
      for (final long b : faces) {
        if (b != a) {
          final long mask = a & b;
          intersect |= mask;
          if (Long.bitCount(mask) == 2) {
            final int lo = Long.numberOfTrailingZeros(mask);
            final int hi = Long.numberOfTrailingZeros(Long.highestOneBit(mask));
            shared[lo] |= 1L << hi;
            shared[hi] |= 1L << lo;
            sharedEdge = true;
          }
        }
      }
    }
    final long roots = intersect == 0 ? united : intersect;
    final List<int[]> bestOrders = new ArrayList<>();
    int[] best = null;
    for (int u = 0; u < s; ++u) {
      if ((roots & 1L << u) != 0) {
        for (int j = 0; j < mP; ++j) {
          final int v = adj[u][j];
          if (v >= 0 && (!sharedEdge || (shared[u] & 1L << v) != 0)) {
            for (int sign = 1; sign >= (mOriented ? 1 : -1); sign -= 2) {
              final int[] perm = new int[s];
              final int[] candidate = code(adj, u, j, sign, perm);
              final int relation = best == null ? -1 : Arrays.compare(candidate, best);
              if (relation < 0) {
                best = candidate;
                bestOrders.clear();
              }
              if (relation <= 0) {
                bestOrders.add(perm);
              }
            }
          }
        }
      }
    }
    final PortCode key = new PortCode(best);
    final Map<PortCode, Shape> layer = mLayers.get(s - mStart);
    if (s == mSize ? mFinalCodes.add(key) : !layer.containsKey(key)) {
      final List<int[]> group = new ArrayList<>();
      final int[] first = bestOrders.get(0);
      for (final int[] next : bestOrders) {
        final int[] perm = new int[s];
        for (int k = 0; k < s; ++k) {
          perm[first[k]] = next[k];
        }
        group.add(perm);
      }
      final int[] edgeList = edges.stream().mapToInt(Integer::intValue).toArray();
      if (s == mSize) {
        mFinalCorrection = mFinalCorrection.add(injective(s, edgeList, faces, group, first));
      } else {
        layer.put(key, new Shape(tiles, edgeList, faces, group));
      }
    }
  }

  /**
   * Return the correction to the marked-tree and ring formula.
   * @return signed correction
   */
  public Z correction() {
    final Set<Tile> ring = face(mTiling.origin(), 0);
    for (final Tile t : ring) {
      join(t, ring, new HashSet<>(ring), Math.max(0, mSize - 2 * mQ + 1));
    }
    Z total = Z.ZERO;
    for (int s = mStart; s < mSize; ++s) {
      mSeen.get(s - mStart).clear();
      for (final Shape shape : mLayers.get(s - mStart).values()) {
        total = total.add(new ProjectedPolyformCore(s, mSize, mQ, shape.mEdges, shape.mFaces, shape.mGroup).correction());
        final Set<Tile> add = new HashSet<>();
        for (final Tile t : shape.mTiles) {
          add.addAll(Arrays.asList(mTiling.neighbors(t)));
        }
        add.removeAll(shape.mTiles);
        for (final Tile t : add) {
          final Set<Tile> next = new HashSet<>(shape.mTiles);
          next.add(t);
          record(next);
        }
      }
      mLayers.get(s - mStart).clear();
    }
    return total.add(mFinalCorrection);
  }
}
