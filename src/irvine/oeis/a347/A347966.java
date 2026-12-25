package irvine.oeis.a347;

import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347966 Number of maximal matchings in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A347966 extends LambdaSequence {

  /** Construct the sequence. */
  public A347966() {
    super(1, n -> sum(new MatulaTree(n).root()));
  }

  private static Z sum(final Node root) {
    final Z[] a = states(root);
    return a[1].add(a[2]);
  }

  private static Z[] states(final Node v) {
    // Matched to the parent, matched to a child, or unmatched.
    Z parent = Z.ONE;
    Z child = Z.ZERO;
    Z unmatched = Z.ONE;
    for (final Node w : v.children()) {
      final Z[] a = states(w);
      final Z free = a[1].add(a[2]);
      child = child.multiply(free).add(parent.multiply(a[0]));
      parent = parent.multiply(free);
      unmatched = unmatched.multiply(a[1]);
    }
    return new Z[] {parent, child, unmatched};
  }
}
