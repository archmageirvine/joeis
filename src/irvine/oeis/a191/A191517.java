package irvine.oeis.a191;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A191517 Maximum edge-degree in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A191517 extends LambdaSequence {

  /** Construct the sequence. */
  public A191517() {
    super(2, n -> Z.valueOf(new MatulaTree(n).nodes().skip(1).mapToInt(v -> v.degree() + v.parent().degree() - 2).max().orElse(0)));
  }
}
