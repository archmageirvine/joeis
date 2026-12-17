package irvine.oeis.a109;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A109082 Depth of rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A109082 extends LambdaSequence {

  /** Construct the sequence. */
  public A109082() {
    super(1, n -> Z.valueOf(new MatulaTree(n).height()));
  }
}
