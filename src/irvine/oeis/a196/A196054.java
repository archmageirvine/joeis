package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196054 The second Zagreb index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196054 extends LambdaSequence {

  /** Construct the sequence. */
  public A196054() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().skip(1).mapToLong(v -> (long) v.degree() * v.parent().degree()).sum()));
  }
}
