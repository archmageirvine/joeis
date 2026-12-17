package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184159 The difference between the levels of the highest and lowest leaves in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184159 extends LambdaSequence {

  /** Construct the sequence. */
  public A184159() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return Z.valueOf(t.height() - t.root().escape());
    });
  }
}
