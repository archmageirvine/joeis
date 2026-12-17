package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198332 The Platt index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198332 extends LambdaSequence {

  /** Construct the sequence. */
  public A198332() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToLong(v -> (long) v.degree() * (v.degree() - 1)).sum()));
  }
}
