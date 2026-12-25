package irvine.oeis.a214;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A214578 Irregular triangle read by rows: if the rooted tree with Matula-Goebel number n is a generalized Bethe tree, then row n is the sequence of the associated partition numbers; otherwise, row n consists of a single 0.
 * @author Gregory Morse
 */
public class A214578 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A214578() {
    super(1, A214578::degrees);
  }

  private static List<Z> degrees(final MatulaTree tree) {
    final int[] levels = new int[tree.height() + 1];
    Arrays.fill(levels, -1);
    final int[] sizes = new int[levels.length];
    for (final MatulaTree.Node v : tree.nodes().toArray(MatulaTree.Node[]::new)) {
      final int k = v.level();
      if (levels[k] >= 0 && levels[k] != v.outdegree()) {
        return List.of(Z.ZERO);
      }
      levels[k] = v.outdegree();
      ++sizes[k];
    }
    final List<Z> result = new ArrayList<>();
    for (int k = levels.length - 1; k > 0; --k) {
      result.add(Z.valueOf(sizes[k]));
    }
    return result.isEmpty() ? List.of(Z.ZERO) : result;
  }
}
