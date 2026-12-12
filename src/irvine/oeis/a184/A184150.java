package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A184150 1/4 the number of (n+1)X7 0..3 arrays with every 2X2 subblock having at least two equal elements connected horizontally or vertically.
 * @author Gregory Morse
 */
public class A184150 extends LambdaSequence {

  /** Construct the sequence. */
  public A184150() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.EQUAL_EDGE, false, true));
  }

  private A184150(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 7).divide(4));
  }
}
