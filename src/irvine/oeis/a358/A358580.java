package irvine.oeis.a358;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358580 Difference between the number of leaves and the number of internal (non-leaf) nodes in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A358580 extends LambdaSequence {

  /** Construct the sequence. */
  public A358580() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.leaves() - t.internal());
    });
  }
}
