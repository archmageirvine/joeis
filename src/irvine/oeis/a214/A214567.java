package irvine.oeis.a214;

import java.util.HashSet;
import java.util.Set;

import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214567 Maximum number of distinct rooted trees obtained from the rooted tree with Matula-Goebel number n by adding one pendant edge at one of its vertices.
 * @author Gregory Morse
 */
public class A214567 extends LambdaSequence {

  /** Construct the sequence. */
  public A214567() {
    super(1, n -> Z.valueOf(orbits(new MatulaTree(n).root())));
  }

  private static long orbits(final Node node) {
    final Set<Long> branches = new HashSet<>();
    long count = 1;
    for (final Node child : node.children()) {
      if (branches.add(child.number())) {
        count += orbits(child);
      }
    }
    return count;
  }
}
