package irvine.math.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Exact connected tile sets in a regular hyperbolic tiling. The reflection
 * group of the chamber with angles pi/p, pi/q and pi/2 acts on frames over
 * the cyclotomic integers. A frame's last column identifies its tile.
 * @author Gregory Morse
 */
public final class HyperbolicTiling {
  private static final int CACHE_SIZE = 2048;

  private static final class Cache<K, V> extends LinkedHashMap<K, V> {
    private Cache() {
      super(CACHE_SIZE, 0.75f, true);
    }

    @Override
    protected boolean removeEldestEntry(final Map.Entry<K, V> eldest) {
      return size() > CACHE_SIZE;
    }
  }

  private static final class Frame {
    private final Z[][] mColumns;

    private Frame(final Z[][] columns) {
      mColumns = columns;
    }
  }

  static final class Tile {
    private final Frame mFrame;
    private final int mHash;

    private Tile(final Frame frame) {
      mFrame = frame;
      mHash = Arrays.hashCode(frame.mColumns[2]);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj == this || obj instanceof Tile
        && Arrays.equals(mFrame.mColumns[2], ((Tile) obj).mFrame.mColumns[2]);
    }
  }

  private final int mP;
  private final int mDegree;
  private final Z[][] mPScale;
  private final Z[][] mQScale;
  private final Map<Tile, Tile> mTiles = new Cache<>();
  private final Map<Frame, Tile[]> mNeighborCache = new Cache<>();
  private final Tile mOrigin;

  /**
   * Construct the tiling.
   * @param p number of sides per tile
   * @param q number of tiles meeting at a vertex
   */
  public HyperbolicTiling(final int p, final int q) {
    if (p < 3 || q < 3 || (p - 2L) * (q - 2L) <= 4) {
      throw new IllegalArgumentException();
    }
    mP = p;
    final int order = Z.valueOf(2L * p).lcm(Z.valueOf(2L * q)).intValueExact();
    final Polynomial<Z> modulus = cyclotomic(order);
    mDegree = modulus.degree();
    final Z[][] powers = new Z[order + mDegree][mDegree];
    Arrays.fill(powers[0], Z.ZERO);
    powers[0][0] = Z.ONE;
    for (int k = 1; k < powers.length; ++k) {
      final Z[] previous = powers[k - 1];
      final Z lead = previous[mDegree - 1];
      for (int j = 0; j < mDegree; ++j) {
        powers[k][j] = (j == 0 ? Z.ZERO : previous[j - 1]).subtract(lead.multiply(modulus.coeff(j)));
      }
    }
    mPScale = cosine(powers, order, p);
    mQScale = cosine(powers, order, q);
    final Z[][] starting = new Z[3][3 * mDegree];
    for (int k = 0; k < 3; ++k) {
      Arrays.fill(starting[k], Z.ZERO);
      starting[k][k * mDegree] = Z.ONE;
    }
    mOrigin = tile(new Frame(starting));
  }

  // Divide by the proper cyclotomic factors of x^d-1, in divisor order.
  private static Polynomial<Z> cyclotomic(final int order) {
    final PolynomialRingField<Z> ring = new PolynomialRingField<>(IntegerField.SINGLETON);
    final Map<Integer, Polynomial<Z>> polynomials = new LinkedHashMap<>();
    for (int d = 1; d <= order; ++d) {
      if (order % d == 0) {
        Polynomial<Z> p = ring.negate(ring.oneMinusXToTheN(d));
        for (final Map.Entry<Integer, Polynomial<Z>> e : polynomials.entrySet()) {
          if (d % e.getKey() == 0) {
            p = ring.divide(p, e.getValue());
          }
        }
        polynomials.put(d, p);
      }
    }
    return polynomials.get(order);
  }

  Tile origin() {
    return mOrigin;
  }

  // Multiplication by twice the cosine is the sum of two cyclotomic shifts.
  private Z[][] cosine(final Z[][] powers, final int order, final int n) {
    final int shift = order / (2 * n);
    final Z[][] matrix = new Z[mDegree][mDegree];
    for (int i = 0; i < mDegree; ++i) {
      for (int j = 0; j < mDegree; ++j) {
        matrix[i][j] = powers[i + shift][j].add(powers[i + order - shift][j]);
      }
    }
    return matrix;
  }

  private void addProduct(final Z[] out, final Z[] in, final Z[][] matrix) {
    for (int base = 0; base < out.length; base += mDegree) {
      for (int i = 0; i < mDegree; ++i) {
        final Z value = in[base + i];
        if (!value.isZero()) {
          for (int j = 0; j < mDegree; ++j) {
            if (!matrix[i][j].isZero()) {
              out[base + j] = out[base + j].add(value.multiply(matrix[i][j]));
            }
          }
        }
      }
    }
  }

  private Frame reflect(final Frame old, final int j) {
    // Right multiplication by the jth reflection changes just column j.
    final Z[][] columns = old.mColumns.clone();
    final Z[] changed = new Z[3 * mDegree];
    for (int k = 0; k < changed.length; ++k) {
      changed[k] = columns[j][k].negate();
    }
    if (j != 2) {
      addProduct(changed, columns[1 - j], mPScale);
    }
    if (j != 0) {
      addProduct(changed, columns[3 - j], mQScale);
    }
    columns[j] = changed;
    return new Frame(columns);
  }

  private Tile tile(final Frame frame) {
    final Tile candidate = new Tile(frame);
    return mTiles.computeIfAbsent(candidate, t -> t);
  }

  Tile[] neighbors(final Tile t) {
    return mNeighborCache.computeIfAbsent(t.mFrame, f -> {
      Frame frame = f;
      final Tile[] out = new Tile[mP];
      for (int j = 0; j < mP; ++j) {
        // Two reflections, so all stored frames have consistent orientation.
        out[j] = tile(reflect(reflect(frame, 2), 0));
        frame = reflect(reflect(frame, 0), 1);
      }
      return out;
    });
  }

  private int port(final Tile from, final Tile to) {
    final Tile[] adjacent = neighbors(from);
    for (int j = 0; j < adjacent.length; ++j) {
      if (adjacent[j].equals(to)) {
        return j;
      }
    }
    throw new IllegalStateException();
  }

  // An ordered BFS code determines the animal relative to the initial
  // tile and port. Compare candidate codes as soon as a difference occurs.
  private int encode(final Set<Tile> animal, final Tile root, final int first,
                     final int direction, final int[] code, final boolean compare) {
    final List<Tile> queue = new ArrayList<>();
    final Map<Tile, Integer> labels = new HashMap<>();
    final int[] starts = new int[animal.size()];
    starts[0] = first;
    queue.add(root);
    labels.put(root, 1);
    int pos = 0;
    for (int j = 0; j < queue.size(); ++j) {
      final Tile t = queue.get(j);
      final Tile[] adjacent = neighbors(t);
      for (int k = 0; k < mP; ++k) {
        final Tile u = adjacent[Math.floorMod(starts[j] + direction * k, mP)];
        int label = 0;
        if (animal.contains(u)) {
          final Integer old = labels.get(u);
          if (old == null) {
            starts[queue.size()] = port(u, t);
            queue.add(u);
            label = queue.size();
            labels.put(u, label);
          } else {
            label = old;
          }
        }
        if (compare) {
          if (label != code[pos]) {
            return Integer.compare(label, code[pos]);
          }
        } else {
          code[pos] = label;
        }
        ++pos;
      }
    }
    return 0;
  }

  private boolean canonical(final Set<Tile> animal, final boolean oriented) {
    final int[] code = new int[animal.size() * mP];
    encode(animal, mOrigin, 0, 1, code, false);
    for (final Tile root : animal) {
      final Tile[] adjacent = neighbors(root);
      for (int j = 0; j < mP; ++j) {
        if (animal.contains(adjacent[j])
          && ((!root.equals(mOrigin) || j != 0) && encode(animal, root, j, 1, code, true) < 0
          || !oriented && encode(animal, root, j, -1, code, true) < 0)) {
          return false;
        }
      }
    }
    return true;
  }

  private Z extend(final int size, final boolean oriented, final Set<Tile> animal,
                   final Set<Tile> pending, final Set<Tile> excluded) {
    if (animal.size() == size) {
      return canonical(animal, oriented) ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    while (!pending.isEmpty()) {
      final Iterator<Tile> it = pending.iterator();
      final Tile u = it.next();
      it.remove();
      animal.add(u);
      final Set<Tile> next = new HashSet<>(pending);
      for (final Tile adjacent : neighbors(u)) {
        if (!animal.contains(adjacent) && !excluded.contains(adjacent)) {
          next.add(adjacent);
        }
      }
      total = total.add(extend(size, oriented, animal, next, new HashSet<>(excluded)));
      animal.remove(u);
      excluded.add(u);
    }
    return total;
  }

  /**
   * Count connected sets of tiles, up to tiling isometry.
   * @param size number of tiles
   * @param oriented true if reflections are excluded
   * @return orbit count
   */
  public Z count(final int size, final boolean oriented) {
    if (size < 0) {
      throw new IllegalArgumentException();
    }
    if (size <= 1) {
      return Z.ONE;
    }
    // Every nontrivial orbit has a representative containing the
    // first oriented edge. Among them count only the least BFS code.
    final Tile adjacent = neighbors(mOrigin)[0];
    final Set<Tile> animal = new HashSet<>(List.of(mOrigin, adjacent));
    final Set<Tile> pending = new HashSet<>(Arrays.asList(neighbors(mOrigin)));
    pending.addAll(Arrays.asList(neighbors(adjacent)));
    pending.removeAll(animal);
    return extend(size, oriented, animal, pending, new HashSet<>());
  }
}
