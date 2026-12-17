package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196057 Number of sibling pairs in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196057 extends LambdaSequence {

  /** Construct the sequence. */
  public A196057() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToLong(v -> (long) v.outdegree() * (v.outdegree() - 1) / 2).sum()));
  }
}
