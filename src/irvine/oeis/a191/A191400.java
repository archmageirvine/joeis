package irvine.oeis.a191;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A191400 Number of nonroot vertices of degree 2 in the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A191400 extends LambdaSequence {

  /** Construct the sequence. */
  public A191400() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().skip(1).filter(v -> v.degree() == 2).count()));
  }
}
