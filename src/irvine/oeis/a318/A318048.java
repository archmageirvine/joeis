package irvine.oeis.a318;

import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318048 Size of the span of the unlabeled rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A318048 extends LambdaSequence {

  /** Construct the sequence. */
  public A318048() {
    super(1, n -> count(new MatulaTree(n).root()));
  }

  private static Set<String> restricted(final Node root, final Set<String> span) {
    Set<String> bodies = Set.of("");
    for (final Node child : root.children()) {
      final Set<String> branches = restricted(child, span);
      final Set<String> next = new HashSet<>();
      for (final String body : bodies) {
        for (final String branch : branches) {
          next.add(body + branch);
        }
      }
      bodies = next;
    }
    final Set<String> result = new HashSet<>();
    result.add("()");
    for (final String body : bodies) {
      result.add("(" + body + ")");
    }
    span.addAll(result);
    return result;
  }

  private static Z count(final Node node) {
    final Set<String> span = new HashSet<>();
    restricted(node, span);
    return Z.valueOf(span.size());
  }
}
