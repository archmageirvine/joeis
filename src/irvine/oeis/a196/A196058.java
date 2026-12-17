package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196058 Diameter (i.e., largest distance between two vertices) of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196058 extends LambdaSequence {

  /** Construct the sequence. */
  public A196058() {
    super(1, n -> Z.valueOf(new MatulaTree(n).diameter()));
  }
}
