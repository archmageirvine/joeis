package irvine.oeis.a001;

import irvine.math.graph.GraphUtils;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;

/**
 * A001435 Number of connected graphs with n nodes and n+1 edges.
 * @author Sean A. Irvine
 */
public class A001435 extends A001430 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mGf;

  // Unordered sets of two or three nonempty paths. If the endpoints
  // are interchanged, paths in odd cycles must also be reversed.
  private Series<Q> paths(final Series<Q> odd, final Series<Q> even) {
    final Series<Q> pair = RING.divide(RING.add(RING.square(odd), even), Q.TWO);
    final Series<Q> triples = RING.add(RING.pow(odd, 3), RING.multiply(RING.multiply(odd, even), Q.THREE));
    return RING.add(pair, RING.divide(RING.add(triples, RING.multiply(RING.substitute(odd, 3), Q.TWO)), Q.SIX));
  }

  {
    // Remove pendant trees. The remaining bicyclic core is a figure
    // eight, a barbell or a theta graph. Each vertex carries a rooted tree.
    final Series<Q> t = Series.create(new A000081());
    final Series<Q> t2 = RING.substitute(t, 2);
    final Series<Q> strings = RING.inverse(RING.subtract(RING.one(), t));
    final Series<Q> palindromes = RING.divide(RING.add(RING.one(), t), RING.subtract(RING.one(), t2));
    // A loop at a branch vertex has at least two internal vertices,
    // with the two orientations identified.
    final Series<Q> loop = RING.subtract(RING.divide(RING.add(strings, palindromes), Q.TWO), RING.add(RING.one(), t));
    final Series<Q> loops = RING.square(loop);
    final Series<Q> loop2 = RING.substitute(loop, 2);
    final Series<Q> figureEight = RING.multiply(t, RING.add(loops, loop2));
    final Series<Q> barbell = RING.add(RING.multiply(RING.square(t), RING.multiply(loops, strings)),
      RING.multiply(t2, RING.multiply(loop2, palindromes)));
    // At most one direct edge between the two branch vertices.
    final Series<Q> nonempty = RING.subtract(strings, RING.one());
    final Series<Q> even = RING.substitute(nonempty, 2);
    final Series<Q> theta = RING.add(RING.multiply(RING.square(t), paths(nonempty, even)),
      RING.multiply(t2, paths(RING.subtract(palindromes, RING.one()), even)));
    mGf = RING.divide(RING.add(figureEight, RING.add(barbell, theta)), Q.TWO);
  }

  protected Z numberConnectedGraphs(final int nodes, final int edges) {
    if (nodes < 1 || edges < 0) {
      return Z.ZERO;
    }
    return edges == nodes + 1 ? mGf.coeff(nodes).toZ() : GraphUtils.numberUnlabelledConnectedGraphs(nodes, edges);
  }

  @Override
  public Z next() {
    return numberConnectedGraphs(++mN, mN + 1);
  }
}
