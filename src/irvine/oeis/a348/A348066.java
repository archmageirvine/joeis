package irvine.oeis.a348;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348066 Matula-Goebel tree number of tree n with all duplicate sibling subtrees reduced to one copy of each.
 * @author Gregory Morse
 */
public class A348066 extends LambdaSequence {

  /** Construct the sequence. */
  public A348066() {
    super(1, n -> reduce(new MatulaTree(n).root()));
  }

  private static Z reduce(final Node node) {
    final Set<Z> branches = new HashSet<>();
    for (final Node child : node.children()) {
      branches.add(reduce(child));
    }
    Z result = Z.ONE;
    for (final Z branch : branches) {
      result = result.multiply(Functions.PRIME.z(branch));
    }
    return result;
  }
}
