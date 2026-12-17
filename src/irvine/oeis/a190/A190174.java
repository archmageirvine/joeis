package irvine.oeis.a190;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A190174 Number of vertices of even degree in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A190174 extends LambdaSequence {

  /** Construct the sequence. */
  public A190174() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().filter(v -> (v.degree() & 1) == 0).count()));
  }
}
