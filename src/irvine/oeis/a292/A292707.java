package irvine.oeis.a292;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.IndependentSetSweep;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292707 Number of independent vertex sets and vertex covers in the n-Sierpinski carpet graph.
 * @author Georg Fischer
 */
public class A292707 extends LambdaSequence {

  /**
   * Construct the carpet in diagonal order to limit the frontier width.
   * @param n iteration
   * @return carpet graph
   */
  public static Graph carpet(final long n) {
    final int side = Z.THREE.pow(n).intValueExact();
    final Graph g = GraphFactory.create(Z.ONE.shiftLeft(3 * n).intValueExact());
    final int[] previous = new int[side + 1];
    int v = 0;
    for (int d = 0; d < 2 * side - 1; ++d) {
      for (int x = Math.min(d, side - 1); x >= Math.max(0, d - side + 1); --x) {
        final int y = d - x;
        if (hole(x, y)) {
          previous[x + 1] = 0;
        } else {
          if (previous[x] != 0) {
            g.addEdge(v, previous[x] - 1);
          }
          if (previous[x + 1] != 0) {
            g.addEdge(v, previous[x + 1] - 1);
          }
          previous[x + 1] = ++v;
        }
      }
    }
    return g;
  }

  private static boolean hole(final int x, final int y) {
    for (int s = 1; s <= x && s <= y; s *= 3) {
      if ((x / s) % 3 == 1 && (y / s) % 3 == 1) {
        return true;
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param edges count matchings rather than independent vertex sets
   */
  protected A292707(final boolean edges) {
    super(1, n -> IndependentSetSweep.count(carpet(n), edges));
  }

  /** Construct the sequence. */
  public A292707() {
    this(false);
  }
}
