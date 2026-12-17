package irvine.oeis.a224;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A224458 The Gordon-Scantlebury index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A224458 extends LambdaSequence {

  /** Construct the sequence. */
  public A224458() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances().filter(x -> x == 2).count()));
  }
}
