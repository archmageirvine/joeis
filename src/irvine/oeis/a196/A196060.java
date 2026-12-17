package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196060 The hyper-Wiener index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196060 extends LambdaSequence {

  /** Construct the sequence. */
  public A196060() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances().mapToLong(x -> (long) x * (x + 1) / 2).sum()));
  }
}
