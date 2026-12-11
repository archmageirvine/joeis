package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A210297 Half the number of (n+1) X 6 0..3 arrays with every 2 X 2 subblock having at most one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A210297 extends LambdaSequence {

  /** Construct the sequence. */
  public A210297() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3, 4));
  }

  private A210297(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 6).divide(2));
  }
}
