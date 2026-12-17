package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184162 Number of chains in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184162 extends LambdaSequence {

  /** Construct the sequence. */
  public A184162() {
    super(1, n -> new MatulaTree(n).nodes().map(v -> Z.ONE.shiftLeft(v.level())).reduce(Z.ZERO, Z::add));
  }
}
