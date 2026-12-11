package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A210274 Half the number of (n+1)X7 0..2 arrays with every 2X2 subblock having two or three distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A210274 extends LambdaSequence {

  /** Construct the sequence. */
  public A210274() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 2, 3));
  }

  private A210274(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 7).divide(2));
  }
}
