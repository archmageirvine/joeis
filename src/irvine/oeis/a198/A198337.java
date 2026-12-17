package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198337 Radius of rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198337 extends LambdaSequence {

  /** Construct the sequence. */
  public A198337() {
    super(1, n -> Z.valueOf((new MatulaTree(n).diameter() + 1) / 2));
  }
}
