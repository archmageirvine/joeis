package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A184373 1/3 the number of (n+1)X7 0..2 arrays with every 2X2 subblock having at least two equal elements connected horizontally or vertically.
 * @author Gregory Morse
 */
public class A184373 extends LambdaSequence {

  /** Construct the sequence. */
  public A184373() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.EQUAL_EDGE, false, true));
  }

  private A184373(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 7).divide(3));
  }
}
