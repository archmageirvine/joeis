package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Sums of tree indices over all connected subtrees of a Matula tree.
 * @author Gregory Morse
 */
public class MatulaSubtreeIndices extends LambdaSequence {

  /** Chosen subtree statistic. */
  protected enum Index {
    /** Wiener index. */
    WIENER,
    /** Hyper-Wiener index. */
    HYPER_WIENER,
    /** First Zagreb index. */
    ZAGREB_ONE,
    /** Second Zagreb index. */
    ZAGREB_TWO
  }

  /**
   * Choose the statistic summed over subtrees.
   * @param index index of a subtree
   */
  protected MatulaSubtreeIndices(final Index index) {
    super(1, n -> total(new MatulaTree(n), index));
  }

  private static List<Node> neighbors(final Node v) {
    final List<Node> result = new ArrayList<>(v.children());
    if (v.parent() != null) {
      result.add(v.parent());
    }
    return result;
  }

  private static Z rootChoices(final Node v, final Node previous) {
    Z count = Z.ONE;
    for (final Node w : neighbors(v)) {
      if (w != previous) {
        count = count.multiply(rootChoices(w, v).add(1));
      }
    }
    return count;
  }

  private static void trace(final Node v, final Node previous, final int length, final Z choices, final Z[] counts) {
    counts[length] = counts[length].add(choices);
    for (final Node w : neighbors(v)) {
      if (w != previous) {
        final Z next = rootChoices(w, v);
        trace(w, v, length + 1, choices.divide(next.add(1)).multiply(next), counts);
      }
    }
  }

  private static Z total(final MatulaTree tree, final Index index) {
    final Z[] counts = new Z[Math.max(4, tree.size())];
    Arrays.fill(counts, Z.ZERO);
    tree.nodes().forEach(v -> trace(v, null, 0, rootChoices(v, null), counts));
    // Nonempty paths were counted once from each endpoint.
    switch (index) {
      case ZAGREB_ONE:
        return counts[1].add(counts[2]);
      case ZAGREB_TWO:
        return counts[1].add(counts[2].multiply2()).add(counts[3]).divide2();
      default:
        Z sum = Z.ZERO;
        for (int d = 1; d < counts.length; ++d) {
          final long weight = index == Index.WIENER ? d : d * (d + 1L) / 2;
          sum = sum.add(counts[d].multiply(weight));
        }
        return sum.divide2();
    }
  }
}
