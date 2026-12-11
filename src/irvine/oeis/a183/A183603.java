package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A183603 T(n,k)=1/6 the number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock containing all three values.
 * @author Gregory Morse
 */
public class A183603 extends LambdaArray {

  /** Construct the sequence. */
  public A183603() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_VALUES, false, true, 3));
  }

  private A183603(final BlockConstraintArray blocks) {
    super(1, 1, 1, -1, (n, k) -> blocks.matrixElement(n + 1, k + 1).divide(6));
  }
}
