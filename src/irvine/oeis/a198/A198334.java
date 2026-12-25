package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A198334 The Balaban centric index of the rooted tree having Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198334 extends LambdaSequence {

  /** Construct the sequence. */
  public A198334() {
    super(1, n -> MatulaTreeRows.pruningPartition(new MatulaTree(n)).stream().map(Z::square).reduce(Z.ZERO, Z::add));
  }
}
