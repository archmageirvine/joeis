package irvine.oeis.partition;

import java.util.Arrays;
import java.util.function.BiPredicate;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.nauty.Multigraph;
import irvine.math.nauty.Nauty;
import irvine.math.nauty.NautySet;
import irvine.math.nauty.OptionBlk;
import irvine.math.nauty.StatsBlk;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Connected unlabeled incidence structures by weight.
 * @author Gregory Morse
 */
public class ConnectedIncidenceSequence extends Sequence0 {

  /** Permitted repetitions. */
  public enum Type {
    /** Distinct nonempty sets. */
    SETS,
    /** Repeated sets allowed. */
    REPEATED,
    /** Repeated sets and repeated elements within each set allowed. */
    MULTISETS
  }

  private final Type mType;
  private final BiPredicate<Graph, Integer> mAccept;
  private int mN = -1;
  private Z mCount;

  /**
   * Construct the sequence.
   * @param type type of incidence structure
   * @param hasTransversal whether a matching must cover the block vertices
   */
  public ConnectedIncidenceSequence(final Type type, final boolean hasTransversal) {
    mType = type;
    mAccept = (g, k) -> matches(g, k) == hasTransversal;
  }

  private boolean augment(final Graph g, final int block, final int[] owner, final boolean[] seen) {
    for (int v = g.nextVertex(block, -1); v >= 0; v = g.nextVertex(block, v)) {
      if (!seen[v]) {
        seen[v] = true;
        if (owner[v] < 0 || augment(g, owner[v], owner, seen)) {
          owner[v] = block;
          return true;
        }
      }
    }
    return false;
  }

  private boolean matches(final Graph g, final int blocks) {
    final int[] owner = new int[g.order()];
    Arrays.fill(owner, -1);
    for (int k = 0; k < blocks; ++k) {
      if (!augment(g, k, owner, new boolean[g.order()])) {
        return false;
      }
    }
    return true;
  }

  /** Pairwise restriction on the neighborhoods in one color class. */
  public enum Relation {
    /** No restriction. */
    ANY,
    /** No equal neighborhoods. */
    DISTINCT,
    /** No proper containment. */
    WEAK_ANTICHAIN,
    /** No containment, including equality. */
    ANTICHAIN,
    /** Every two neighborhoods meet. */
    INTERSECTING,
    /** Every two neighborhoods are distinct and meet. */
    DISTINCT_INTERSECTING
  }

  /**
   * Count connected binary incidence matrices up to independent row and column permutations.
   * @param rows condition on blocks
   * @param columns condition on elements
   */
  public ConnectedIncidenceSequence(final Relation rows, final Relation columns) {
    mType = Type.REPEATED;
    mAccept = (g, k) -> accepts(g, 0, k, rows) && accepts(g, k, g.order(), columns);
  }

  private boolean accepts(final Graph g, final int start, final int end, final Relation relation) {
    if (relation == Relation.ANY) {
      return true;
    }
    for (int i = start; i < end; ++i) {
      for (int j = start; j < i; ++j) {
        boolean left = false;
        boolean right = false;
        boolean common = false;
        for (int k = 0; k < g.order(); ++k) {
          final boolean a = g.isAdjacent(i, k);
          final boolean b = g.isAdjacent(j, k);
          left |= a && !b;
          right |= b && !a;
          common |= a && b;
        }
        if (!common && (relation == Relation.INTERSECTING || relation == Relation.DISTINCT_INTERSECTING)) {
          return false;
        }
        if (!left && !right && (relation == Relation.DISTINCT || relation == Relation.DISTINCT_INTERSECTING)) {
          return false;
        }
        if ((relation == Relation.ANTICHAIN && !(left && right)) || (relation == Relation.WEAK_ANTICHAIN && left != right)) {
          return false;
        }
      }
    }
    return true;
  }

  private void count(final Graph g, final int[] dist, final int side) {
    // Put the blocks first so multig preserves both color classes.
    final int[] label = new int[g.order()];
    int blocks = 0;
    int end = g.order();
    for (int i = 0; i < label.length; ++i) {
      label[i] = (dist[i] & 1) == side ? blocks++ : --end;
    }
    final Graph h = GraphFactory.create(g.order());
    for (int i = 0; i < g.order(); ++i) {
      for (int j = g.nextVertex(i, i); j >= 0; j = g.nextVertex(i, j)) {
        h.addEdge(label[i], label[j]);
      }
    }
    if ((mType != Type.SETS || accepts(h, 0, blocks, Relation.DISTINCT)) && mAccept.test(h, blocks)) {
      if (h.size() == mN) {
        mCount = mCount.add(1);
      } else {
        // Positive edge multiplicities do not change the matching condition.
        final Multigraph multi = new Multigraph(null);
        multi.multi(h, blocks, mN, mN, mN, -1, false);
        mCount = mCount.add(multi.getGraphsOutputCount());
      }
    }
  }

  private void process(final Graph g) {
    final int n = g.order();
    final int[] dist = g.distanceVector(0);
    count(g, dist, 0);
    // A connected support has two colorings. They are equivalent precisely
    // when an automorphism takes vertex zero to a vertex at odd distance.
    if ((n & 1) == 0) {
      final int[] orbits = new int[n];
      new Nauty(g, new int[n], new int[n], new NautySet(n), orbits, new OptionBlk(), new StatsBlk(), new long[100]);
      for (int k = 1; k < n; ++k) {
        if (orbits[k] == orbits[0] && (dist[k] & 1) != 0) {
          return;
        }
      }
    }
    count(g, dist, 1);
  }

  @Override
  public Z next() {
    mCount = Z.ZERO;
    ++mN;
    for (int v = 2; v <= mN + 1; ++v) {
      if (mType == Type.MULTISETS || (v / 2) * ((v + 1) / 2) >= mN) {
        final GenerateGraphs gen = new GenerateGraphs(1);
        gen.setVertices(v);
        gen.setConnectionLevel(1);
        gen.setMinEdges(mType == Type.MULTISETS ? v - 1 : mN);
        gen.setMaxEdges(mN);
        gen.setProcessor(this::process);
        gen.sanitizeParams();
        gen.run(GenerateGraphs.BIPARTITE, 0, 0);
      }
    }
    return mCount;
  }
}
