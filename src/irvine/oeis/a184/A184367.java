package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A184367 1/3 the number of (n+1) X (n+1) 0..2 arrays with every 2 X 2 subblock having at least two equal elements connected horizontally or vertically.
 * @author Gregory Morse
 */
public class A184367 extends LambdaSequence {

  /** Construct the sequence. */
  public A184367() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.EQUAL_EDGE, false, true));
  }

  private A184367(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), Math.toIntExact(n + 1)).divide(3));
  }
}
