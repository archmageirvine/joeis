package irvine.oeis.a184;

import java.util.Arrays;
import java.util.List;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A184186 Irregular triangle read by rows: row n is the overall Wiener index vector of the rooted tree having Matula-Goebel number n (n&gt;=2).
 * @author Gregory Morse
 */
public class A184186 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A184186() {
    super(2, A184186::vector);
  }

  private static List<Z> vector(final MatulaTree tree) {
    final Z[] counts = new Z[tree.size() - 1];
    Arrays.fill(counts, Z.ZERO);
    for (final Z n : subtrees(tree)) {
      final MatulaTree subtree = new MatulaTree(n.longValueExact());
      if (subtree.size() > 1) {
        final int k = subtree.size() - 2;
        counts[k] = counts[k].add(subtree.distances().asLongStream().sum());
      }
    }
    return Arrays.asList(counts);
  }
}
