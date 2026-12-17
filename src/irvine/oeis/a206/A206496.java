package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;
import irvine.oeis.LambdaSequence;

/**
 * A206496 The Connes-Moscovici weight of the rooted tree with Matula-Goebel number n. It is defined as the number of ways to build up the rooted tree from the one-vertex tree by adding successively edges to the existing vertices.
 * @author Gregory Morse
 */
public class A206496 extends LambdaSequence {

  /** Construct the sequence. */
  public A206496() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Functions.FACTORIAL.z(t.size()).divide(t.treeFactorial().multiply(t.symmetryFactor()));
    });
  }
}
