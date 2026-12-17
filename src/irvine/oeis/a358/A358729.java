package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358729 Difference between the number of nodes and the node-height of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A358729 extends LambdaSequence {

  /** Construct the sequence. */
  public A358729() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.size() - t.height() - 1);
    });
  }
}
