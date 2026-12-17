package irvine.oeis.a366;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;
import java.util.HashMap;
import java.util.Map;

/**
 * A366142 Matula-Goebel numbers of rooted trees which are symmetrical about a straight line passing through the root.
 * @author Gregory Morse
 */
public class A366142 extends FilterNumberSequence {

  private static boolean symmetric(final MatulaTree.Node v) {
    // All branches away from the axis occur in mirror pairs.
    final Map<Long, MatulaTree.Node> odd = new HashMap<>();
    for (final MatulaTree.Node c : v.children()) {
      if (odd.remove(c.number()) == null) {
        odd.put(c.number(), c);
      }
    }
    return odd.isEmpty() || (odd.size() == 1 && symmetric(odd.values().iterator().next()));
  }

  /** Construct the sequence. */
  public A366142() {
    super(1, 1, n -> symmetric(new MatulaTree(n).root()));
  }
}
