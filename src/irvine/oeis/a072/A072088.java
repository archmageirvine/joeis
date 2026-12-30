package irvine.oeis.a072;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.lisp.SExpression;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;

/**
 * A072088 Permutation of natural numbers induced by the automorphism gt-bf-&gt;df (switch from the Breadth First to the Depth First coding for the general trees/parenthesizations) acting on the parenthesizations encoded by A014486.
 * @author Gregory Morse
 */
public class A072088 extends A014486 {

  private static void expand(final SExpression tree, final Queue<SExpression> queue) {
    final SExpression node = queue.remove();
    for (int k = 0; k < tree.size(); ++k) {
      final SExpression child = new SExpression();
      node.add(child);
      queue.add(child);
    }
    for (final SExpression child : tree) {
      expand(child, queue);
    }
  }

  /**
   * Read the degrees in preorder and assign them to nodes in breadth-first order.
   * @param tree input plane tree
   * @return transformed tree
   */
  private static SExpression transform(final SExpression tree) {
    final SExpression root = new SExpression();
    final Queue<SExpression> queue = new ArrayDeque<>();
    queue.add(root);
    expand(tree, queue);
    return root;
  }

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(transform(SExpression.binexp2pars(super.next())).toZ());
  }
}
