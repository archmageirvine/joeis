package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209504 Half the number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock having two or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209504 extends LambdaSequence {

  /** Construct the sequence. */
  public A209504() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, false, 2, 4));
  }

  private A209504(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), Math.toIntExact(n + 1)).divide(2));
  }
}
