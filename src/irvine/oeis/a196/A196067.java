package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196067 Number of pendant vertices in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196067 extends LambdaSequence {

  /** Construct the sequence. */
  public A196067() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(v -> v.degree() == 1).count()));
  }
}
