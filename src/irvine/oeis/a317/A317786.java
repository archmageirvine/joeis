package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A317786 Matula-Goebel numbers of locally connected rooted trees.
 * @author Gregory Morse
 */
public class A317786 extends FilterNumberSequence {

  private static boolean connected(final MatulaTree.Node v) {
    if (v.outdegree() < 2) {
      return true;
    }
    final long[] a = v.children().stream().mapToLong(MatulaTree.Node::number).toArray();
    int end = 1;
    for (int i = 0; i < end; ++i) {
      for (int j = end; j < a.length; ++j) {
        if (Functions.GCD.l(a[i], a[j]) > 1) {
          final long t = a[j];
          a[j] = a[end];
          a[end++] = t;
        }
      }
    }
    return end == a.length;
  }

  /** Construct the sequence. */
  public A317786() {
    super(1, 1, n -> new MatulaTree(n).nodes().allMatch(A317786::connected));
  }
}
