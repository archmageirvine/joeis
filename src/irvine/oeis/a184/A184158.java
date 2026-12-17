package irvine.oeis.a184;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184158 The sum of the odd distances in the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A184158 extends LambdaSequence {

  /** Construct the sequence. */
  public A184158() {
    super(1, n -> Z.valueOf(new MatulaTree(n).distances().filter(x -> (x & 1) != 0).asLongStream().sum()));
  }
}
