package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196063 The Narumi-Katayama index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196063 extends LambdaSequence {

  /** Construct the sequence. */
  public A196063() {
    super(1, n -> new MatulaTree(n).nodes().map(v -> Z.valueOf(v.degree())).reduce(Z.ONE, Z::multiply));
  }
}
