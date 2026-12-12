package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A183782 T(n,k) = half the number of (n+1) X (k+1) binary arrays with no 2 X 2 subblock having exactly 2 ones.
 * @author Gregory Morse
 */
public class A183782 extends LambdaArray {

  /** Construct the sequence. */
  public A183782() {
    this(new BlockConstraintArray(1, 1, 1, 2, Rule.SUM, false, true, 0, 1, 3, 4));
  }

  private A183782(final BlockConstraintArray blocks) {
    super(1, 1, 1, -1, (n, k) -> blocks.matrixElement(n + 1, k + 1).divide(2));
  }
}
