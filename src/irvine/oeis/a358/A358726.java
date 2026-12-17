package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358726 Difference between the node-height and the number of leaves in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A358726 extends LambdaSequence {

  /** Construct the sequence. */
  public A358726() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.height() + 1 - t.leaves());
    });
  }
}
