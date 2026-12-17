package irvine.oeis.a206;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206499 The sum of the distances between all unordered pairs of branch vertices in the rooted tree with Matula-Goebel number n. A branch vertex is a vertex of degree &gt;=3.
 * @author Gregory Morse
 */
public class A206499 extends LambdaSequence {

  /** Construct the sequence. */
  public A206499() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances(v -> v.degree() >= 3).asLongStream().sum()));
  }
}
