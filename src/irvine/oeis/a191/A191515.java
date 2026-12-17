package irvine.oeis.a191;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A191515 Number of vertices of outdegree &gt;=2 in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A191515 extends LambdaSequence {

  /** Construct the sequence. */
  public A191515() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(v -> v.outdegree() >= 2).count()));
  }
}
