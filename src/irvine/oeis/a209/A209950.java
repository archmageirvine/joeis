package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209950 Half the number of (n+1)X8 0..2 arrays with every 2X2 subblock having at most one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A209950 extends LambdaSequence {

  /** Construct the sequence. */
  public A209950() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3, 4));
  }

  private A209950(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 8).divide(2));
  }
}
