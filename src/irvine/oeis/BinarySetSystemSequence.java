package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Set systems in binary-index-of-binary-index (BII) order.
 * Bit k of the code selects the nonempty set with bit mask k+1.
 * @author Gregory Morse
 */
public class BinarySetSystemSequence extends AbstractSequence {

  /** Pairwise conditions preserved by deleting edges. */
  public enum Relation {
    /** No restriction. */
    ANY,
    /** Disjoint edges. */
    DISJOINT,
    /** Comparable edges. */
    CHAIN,
    /** Incomparable edges. */
    ANTICHAIN;

    private boolean accepts(final int a, final int b) {
      final int common = a & b;
      switch (this) {
        case DISJOINT:
          return common == 0;
        case CHAIN:
          return common == a || common == b;
        case ANTICHAIN:
          return common != a && common != b;
        default:
          return true;
      }
    }
  }

  /** A finite family of distinct nonempty subsets of the positive integers. */
  public static final class Family {
    private final Z mCode;
    private final int[] mEdges;
    private final int mUnion;

    Family(final Z code) {
      mCode = code;
      mEdges = new int[code.bitCount()];
      int mask = 0;
      int k = 0;
      for (int i = 0; i < code.bitLength(); ++i) {
        if (code.testBit(i)) {
          mEdges[k++] = i + 1;
          mask |= i + 1;
        }
      }
      mUnion = mask;
    }

    /** Number of edges. */
    public int size() {
      return mEdges.length;
    }

    /** Mask of covered vertices. */
    public int union() {
      return mUnion;
    }

    /** Number of covered vertices. */
    public int vertices() {
      return Integer.bitCount(mUnion);
    }

    /** Whether the vertices form an initial interval. */
    public boolean initial() {
      return (mUnion & (mUnion + 1)) == 0;
    }

    /** Total number of incidences. */
    public long weight() {
      long count = 0;
      for (final int e : mEdges) {
        count += Integer.bitCount(e);
      }
      return count;
    }

    /** Whether every edge has a private vertex. */
    public boolean minimalCover() {
      int seen = 0;
      int repeated = 0;
      for (final int e : mEdges) {
        repeated |= seen & e;
        seen |= e;
      }
      for (final int e : mEdges) {
        if ((e & ~repeated) == 0) {
          return false;
        }
      }
      return true;
    }

    /** Whether all edges have the same size. */
    public boolean uniform() {
      for (final int e : mEdges) {
        if (Integer.bitCount(e) != Integer.bitCount(mEdges[0])) {
          return false;
        }
      }
      return true;
    }

    /** Whether all subsets of the common size are present. */
    public boolean complete() {
      return size() == 0 || (uniform() && Binomial.binomial(vertices(), Integer.bitCount(mEdges[0])).equals(Z.valueOf(size())));
    }

    /** Whether every edge is a pair. */
    public boolean graph() {
      return size() == 0 || (uniform() && Integer.bitCount(mEdges[0]) == 2);
    }

    /** Whether some edge is a singleton. */
    public boolean hasSingleton() {
      for (final int e : mEdges) {
        if (Integer.bitCount(e) == 1) {
          return true;
        }
      }
      return false;
    }

    private int degree(final int v) {
      int count = 0;
      for (final int e : mEdges) {
        if ((e & v) != 0) {
          ++count;
        }
      }
      return count;
    }

    /** Minimum degree among covered vertices. */
    public int minDegree() {
      int min = size();
      for (int v = mUnion; v != 0; v &= v - 1) {
        min = Math.min(min, degree(Integer.lowestOneBit(v)));
      }
      return min;
    }

    /** Maximum degree. */
    public int maxDegree() {
      int max = 0;
      for (int v = mUnion; v != 0; v &= v - 1) {
        max = Math.max(max, degree(Integer.lowestOneBit(v)));
      }
      return max;
    }

    /** Whether all vertices have the same degree. */
    public boolean regular() {
      return minDegree() == maxDegree();
    }

    private int components(final int vertices) {
      int left = vertices;
      int count = 0;
      while (left != 0) {
        int component = Integer.lowestOneBit(left);
        int prev;
        do {
          prev = component;
          for (final int e : mEdges) {
            if ((e & component) != 0) {
              component |= e & left;
            }
          }
        } while (component != prev);
        left &= ~component;
        ++count;
      }
      return count;
    }

    /** Number of nonempty connected components. */
    public int components() {
      return components(mUnion);
    }

    /** Whether there is at most one component. */
    public boolean connected() {
      return components() <= 1;
    }

    /** Acyclicity of the incidence graph. */
    public boolean forest() {
      return weight() == (long) vertices() + size() - components();
    }

    /** Fewest vertices whose deletion disconnects or empties the system. */
    public int cutConnectivity() {
      int min = vertices();
      for (int v = mUnion; v != 0; v = (v - 1) & mUnion) {
        final int removed = Integer.bitCount(mUnion ^ v);
        if (removed < min && components(v) > 1) {
          min = removed;
        }
      }
      return min;
    }

    /** Vertex connectivity, allowing a single remaining vertex. */
    public int vertexConnectivity() {
      return Math.min(cutConnectivity(), Math.max(0, vertices() - 1));
    }

    // A non-spanning cut must leave an intact edge on each side.
    // For a spanning cut we may instead uncover a single vertex.
    private int cut(final boolean spanning) {
      int min = spanning ? minDegree() : size();
      for (int side = mUnion; side != 0; side = (side - 1) & mUnion) {
        int crossing = 0;
        boolean inside = false;
        boolean outside = false;
        for (final int e : mEdges) {
          if ((e & side) == 0) {
            outside = true;
          } else if ((e & side) == e) {
            inside = true;
          } else {
            ++crossing;
          }
        }
        if (inside && outside) {
          min = Math.min(min, crossing);
        }
      }
      return min;
    }

    /** Non-spanning edge connectivity. */
    public int edgeConnectivity() {
      return cut(false);
    }

    /** Spanning edge connectivity. */
    public int spanningConnectivity() {
      return cut(true);
    }

    /** Every two vertices occur together in an edge. */
    public boolean cointersecting() {
      for (int v = mUnion; v != 0; v &= v - 1) {
        int covered = 0;
        for (final int e : mEdges) {
          if ((e & Integer.lowestOneBit(v)) != 0) {
            covered |= e;
          }
        }
        if (covered != mUnion) {
          return false;
        }
      }
      return true;
    }

    /** Pairwise intersecting edges. */
    public boolean intersecting() {
      for (final int e : mEdges) {
        for (final int f : mEdges) {
          if ((e & f) == 0) {
            return false;
          }
        }
      }
      return true;
    }

    /** No vertex belongs to all edges. */
    public boolean emptyIntersection() {
      int common = mUnion;
      for (final int e : mEdges) {
        common &= e;
      }
      return common == 0;
    }

    /** Closed under unions, optionally only for overlapping pairs. */
    public boolean unionClosed(final boolean overlap) {
      for (final int e : mEdges) {
        for (final int f : mEdges) {
          if ((!overlap || (e & f) != 0) && !mCode.testBit((e | f) - 1)) {
            return false;
          }
        }
      }
      return true;
    }

    /** Closed under nonempty intersections. */
    public boolean intersectionClosed() {
      for (final int e : mEdges) {
        for (final int f : mEdges) {
          if ((e & f) != 0 && !mCode.testBit((e & f) - 1)) {
            return false;
          }
        }
      }
      return true;
    }

    /** A topology with the empty set suppressed. */
    public boolean topology() {
      return intersectionClosed() && unionClosed(false);
    }

    /** Closed under taking nonempty subsets. */
    public boolean simplicial() {
      for (final int e : mEdges) {
        for (int v = e; v != 0; v &= v - 1) {
          final int sub = e ^ Integer.lowestOneBit(v);
          if (sub != 0 && !mCode.testBit(sub - 1)) {
            return false;
          }
        }
      }
      return true;
    }

    private boolean distinguishes(final int a, final int b) {
      for (final int e : mEdges) {
        if ((e & a) != 0 && (e & b) == 0) {
          return true;
        }
      }
      return false;
    }

    private boolean dual(final boolean strict) {
      for (int v = mUnion; v != 0; v &= v - 1) {
        final int a = Integer.lowestOneBit(v);
        for (int w = v ^ a; w != 0; w &= w - 1) {
          final int b = Integer.lowestOneBit(w);
          final boolean ab = distinguishes(a, b);
          final boolean ba = distinguishes(b, a);
          if (strict ? !ab && !ba : ab != ba) {
            return false;
          }
        }
      }
      return true;
    }

    /** Distinct incidence sets of vertices. */
    public boolean separating() {
      return dual(true);
    }

    /** No incidence set properly contains another. */
    public boolean weakDualAntichain() {
      return dual(false);
    }

    /** Number of choices of one vertex per edge. */
    public Z choices() {
      Z count = Z.ONE;
      for (final int e : mEdges) {
        count = count.multiply(Integer.bitCount(e));
      }
      return count;
    }

    private Z choose(final int i, final int used, final Set<Integer> sets) {
      if (i == size()) {
        return sets == null || sets.add(used) ? Z.ONE : Z.ZERO;
      }
      Z count = Z.ZERO;
      for (int v = mEdges[i] & ~used; v != 0; v &= v - 1) {
        count = count.add(choose(i + 1, used | Integer.lowestOneBit(v), sets));
      }
      return count;
    }

    /** Number of systems of distinct representatives. */
    public Z representatives() {
      return size() > vertices() ? Z.ZERO : choose(0, 0, null);
    }

    /** Number of distinct image sets of systems of distinct representatives. */
    public Z representativeSets() {
      return size() > vertices() ? Z.ZERO : choose(0, 0, new HashSet<>());
    }

    /** Number of distinct multisets of choices, encoded in base one more than the edge count. */
    public Z representativeMultisets() {
      Set<Z> sums = Set.of(Z.ZERO);
      for (final int e : mEdges) {
        final Set<Z> next = new HashSet<>();
        for (int v = e; v != 0; v &= v - 1) {
          final Z digit = Z.valueOf(size() + 1L).pow(Integer.numberOfTrailingZeros(v));
          for (final Z sum : sums) {
            next.add(sum.add(digit));
          }
        }
        sums = next;
      }
      return Z.valueOf(sums.size());
    }
  }

  private final Relation mRelation;
  private final Function<Family, Z> mStatistic;
  private final Predicate<Family> mSelect;
  private Z mN = Z.ZERO;

  /**
   * Evaluate a statistic on the family encoded by each nonnegative integer.
   * @param statistic function on families
   */
  protected BinarySetSystemSequence(final Function<Family, Z> statistic) {
    super(0);
    mStatistic = statistic;
    mRelation = Relation.ANY;
    mSelect = null;
  }

  /**
   * Enumerate families satisfying a pairwise condition and a predicate.
   * @param relation condition on each pair of edges
   * @param select predicate on the resulting family
   */
  protected BinarySetSystemSequence(final Relation relation, final Predicate<Family> select) {
    super(1);
    mRelation = relation;
    mSelect = select;
    mStatistic = null;
  }

  private boolean compatible(final int bit) {
    for (int i = bit + 1; i < mN.bitLength(); ++i) {
      if (mN.testBit(i) && !mRelation.accepts(i + 1, bit + 1)) {
        return false;
      }
    }
    return true;
  }

  // Set the least possible zero bit and clear lower bits. An incompatible
  // edge cannot be repaired by any selection of lower edges.
  private Z successor() {
    if (mRelation == Relation.ANY) {
      return mN.add(1);
    }
    int bit = 0;
    while (mN.testBit(bit) || !compatible(bit)) {
      ++bit;
    }
    return mN.shiftRight(bit).add(1).shiftLeft(bit);
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mN;
      final Family family = new Family(n);
      mN = successor();
      if (mStatistic != null) {
        return mStatistic.apply(family);
      }
      if (mSelect.test(family)) {
        return n;
      }
    }
  }
}
