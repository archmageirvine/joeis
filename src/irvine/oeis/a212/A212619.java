package irvine.oeis.a212;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212619 Sum of the distances between all unordered pairs of vertices of degree 3 in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212619 extends LambdaSequence {

  /** Construct the sequence. */
  public A212619() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances(v -> v.degree() == 3).asLongStream().sum()));
  }
}
