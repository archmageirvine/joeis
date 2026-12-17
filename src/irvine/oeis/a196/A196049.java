package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196049 Number of branching nodes of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196049 extends LambdaSequence {

  /** Construct the sequence. */
  public A196049() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(v -> v.degree() >= 3).count()));
  }
}
