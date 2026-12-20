package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292036 Wiener index of the n-Menger sponge graph.
 * @author Georg Fischer
 */
public class A292036 extends LambdaSequence {

  private static boolean retained(final int x, final int y, final int z) {
    for (int d = 1; d <= Math.max(x, Math.max(y, z)); d *= 3) {
      final int middle = (x / d % 3 == 1 ? 1 : 0) + (y / d % 3 == 1 ? 1 : 0) + (z / d % 3 == 1 ? 1 : 0);
      if (middle > 1) {
        return false;
      }
    }
    return true;
  }

  private static void connect(final Graph g, final int v, final int neighbor) {
    if (neighbor != 0) {
      g.addEdge(v, neighbor - 1);
    }
  }

  /** Construct the sequence. */
  public A292036() {
    super(1, n -> {
      final Graph g = GraphFactory.create(Z.valueOf(20).pow(n).intValueExact());
      final int side = Z.THREE.pow(n).intValueExact();
      final int[][][] ids = new int[side + 1][side + 1][side + 1];
      int v = 0;
      for (int x = 1; x <= side; ++x) {
        for (int y = 1; y <= side; ++y) {
          for (int z = 1; z <= side; ++z) {
            if (retained(x - 1, y - 1, z - 1)) {
              connect(g, v, ids[x - 1][y][z]);
              connect(g, v, ids[x][y - 1][z]);
              connect(g, v, ids[x][y][z - 1]);
              ids[x][y][z] = ++v;
            }
          }
        }
      }
      // Take one representative under coordinate permutations and reflections.
      Z sum = Z.ZERO;
      final int mid = (side + 1) / 2;
      for (int x = 1; x <= mid; ++x) {
        for (int y = x; y <= mid; ++y) {
          for (int z = y; z <= mid; ++z) {
            if (ids[x][y][z] != 0) {
              // No two coordinates can be central simultaneously.
              final int permutations = x == z ? 1 : x == y || y == z ? 3 : 6;
              final int orbit = permutations * (z == mid ? 4 : 8);
              sum = sum.add(Z.valueOf(Functions.SUM.l(g.distanceVector(ids[x][y][z] - 1))).multiply(orbit));
            }
          }
        }
      }
      return sum.divide2();
    });
  }
}
