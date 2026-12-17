package irvine.oeis.a212;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212618 Sum of the distances between all unordered pairs of vertices of degree 2 in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212618 extends LambdaSequence {

  /** Construct the sequence. */
  public A212618() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances(v -> v.degree() == 2).asLongStream().sum()));
  }
}
