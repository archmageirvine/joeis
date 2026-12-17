package irvine.oeis.a214;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000081;
import irvine.oeis.a061.A061775;

/**
 * A214572 The Matula-Goebel numbers of the rooted trees having 8 vertices.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A214572 extends FiniteSequence {

  private static int[] trees(final int size) {
    final int[] trees = new int[new A000081().a(size).intValueExact()];
    final A061775 nodes = new A061775();
    for (int n = 1, k = 0; k < trees.length; ++n) {
      if (nodes.a(n).intValueExact() == size) {
        trees[k++] = n;
      }
    }
    return trees;
  }

  /** Construct the sequence. */
  public A214572() {
    super(1, FINITE, trees(8));
  }
}
