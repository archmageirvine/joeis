package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196068 Visitation length of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196068 extends LambdaSequence {

  /** Construct the sequence. */
  public A196068() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToLong(v -> v.level() + 1).sum()));
  }
}
