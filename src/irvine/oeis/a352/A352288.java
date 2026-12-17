package irvine.oeis.a352;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A352288 Total cophenetic index of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A352288 extends LambdaSequence {

  /** Construct the sequence. */
  public A352288() {
    super(1, n -> Z.valueOf(new MatulaTree(n).nodes().skip(1).mapToLong(v -> v.leaves() * (v.leaves() - 1) / 2).sum()));
  }
}
