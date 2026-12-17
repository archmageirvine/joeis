package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184157 The sum of the even distances in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184157 extends LambdaSequence {

  /** Construct the sequence. */
  public A184157() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances().filter(x -> (x & 1) == 0).asLongStream().sum()));
  }
}
