package irvine.oeis.a196;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A196053 The first Zagreb index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A196053 extends LambdaSequence {

  /** Construct the sequence. */
  public A196053() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().mapToLong(v -> (long) v.degree() * v.degree()).sum()));
  }
}
