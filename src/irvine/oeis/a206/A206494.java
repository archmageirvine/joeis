package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;
import irvine.oeis.LambdaSequence;

/**
 * A206494 Number of ways to take apart the rooted tree corresponding to the Matula-Goebel number n by sequentially removing terminal edges.
 * @author Gregory Morse
 */
public class A206494 extends LambdaSequence {

  /** Construct the sequence. */
  public A206494() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Functions.FACTORIAL.z(t.size()).divide(t.treeFactorial());
    });
  }
}
