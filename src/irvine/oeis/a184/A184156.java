package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184156 The Wiener polarity index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184156 extends LambdaSequence {

  /** Construct the sequence. */
  public A184156() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances().filter(x -> x == 3).count()));
  }
}
