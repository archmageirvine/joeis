package irvine.oeis.a214;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214574 The Strahler number of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A214574 extends LambdaSequence {

  /** Construct the sequence. */
  public A214574() {
    super(1, n -> Z.valueOf(new MatulaTree(n).root().strahler()));
  }
}
