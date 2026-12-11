package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209782 Half the number of (n+1)X4 0..3 arrays with every 2X2 subblock having exactly one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A209782 extends LambdaSequence {

  /** Construct the sequence. */
  public A209782() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3));
  }

  private A209782(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 4).divide(2));
  }
}
