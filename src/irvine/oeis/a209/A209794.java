package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209794 Half the number of (n+1)X7 0..2 arrays with every 2X2 subblock having exactly one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A209794 extends LambdaSequence {

  /** Construct the sequence. */
  public A209794() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3));
  }

  private A209794(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 7).divide(2));
  }
}
