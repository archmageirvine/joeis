package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A209909 Half the number of (n+1) X 5 0..3 arrays with every 2 X 2 subblock having two or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209909 extends LambdaSequence {

  /** Construct the sequence. */
  public A209909() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 2, 4));
  }

  private A209909(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 5).divide(2));
  }
}
