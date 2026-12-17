package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358724 Difference between the number of internal (non-leaf) nodes and the edge-height of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A358724 extends LambdaSequence {

  /** Construct the sequence. */
  public A358724() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.internal() - t.height());
    });
  }
}
