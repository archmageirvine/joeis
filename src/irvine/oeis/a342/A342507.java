package irvine.oeis.a342;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342507 Number of internal nodes in rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A342507 extends LambdaSequence {

  /** Construct the sequence. */
  public A342507() {
    super(1, n -> Z.valueOf(new MatulaTree(n).internal()));
  }
}
