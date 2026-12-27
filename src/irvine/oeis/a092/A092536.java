package irvine.oeis.a092;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.graph.Graph;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.games.PlatonicGraphs;

/**
 * A092536 Sorted numbers of edges in the Archimedean polyhedra.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A092536 extends FiniteSequence {

  private static Z count(final int dimension, final int vertices, final int degree) {
    final int edges = vertices * degree / 2;
    return Z.valueOf(dimension == 0 ? vertices : dimension == 1 ? edges : 2 + edges - vertices);
  }

  private static List<Z> counts(final int dimension) {
    final List<Z> res = new ArrayList<>();
    for (final Graph g : PlatonicGraphs.graphs()) {
      final int e = g.size();
      res.add(count(dimension, 2 * e, 3)); // Truncate: one vertex at each end of each edge.
      if (g.order() > 4 && 2 * e == 3 * g.order()) {
        // The other constructions are common to each dual pair.
        res.add(count(dimension, e, 4)); // Rectify
        res.add(count(dimension, 2 * e, 4)); // Cantellate
        res.add(count(dimension, 4 * e, 3)); // Omnitruncate
        res.add(count(dimension, 2 * e, 5)); // Snub
      }
    }
    Collections.sort(res);
    return res;
  }

  /**
   * Construct the sequence.
   * @param dimension dimension of the faces to count
   */
  protected A092536(final int dimension) {
    super(1, FINITE, counts(dimension));
  }

  /** Construct the sequence. */
  public A092536() {
    this(1);
  }
}
