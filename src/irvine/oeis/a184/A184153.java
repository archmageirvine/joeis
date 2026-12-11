package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A184153 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having at least two equal elements connected horizontally or vertically.
 * @author Gregory Morse
 */
public class A184153 extends LambdaArray {

  /** Construct the sequence. */
  public A184153() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.EQUAL_EDGE, false, true));
  }

  private A184153(final BlockConstraintArray blocks) {
    super(1, 1, 1, -1, (n, k) -> blocks.matrixElement(n + 1, k + 1).divide(4));
  }
}
