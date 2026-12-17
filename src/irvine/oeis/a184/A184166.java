package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184166 The level of the lowest leaf of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184166 extends LambdaSequence {

  /** Construct the sequence. */
  public A184166() {
    super(1, n -> Z.valueOf(new MatulaTree(n).root().escape()));
  }
}
