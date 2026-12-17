package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196064 The 2nd multiplicative Zagreb index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196064 extends LambdaSequence {

  /** Construct the sequence. */
  public A196064() {
    super(1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return n == 1 ? Z.ZERO : t.nodes().map(v -> Z.valueOf(v.degree()).pow(v.degree())).reduce(Z.ONE, Z::multiply);
    });
  }
}
