package irvine.oeis.a210;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A210300 T(n,k)=Half the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having at most one duplicate clockwise edge difference.
 * @author Gregory Morse
 */
public class A210300 extends LambdaArray {

  /** Construct the sequence. */
  public A210300() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 3, 4));
  }

  private A210300(final BlockConstraintArray blocks) {
    super(1, 1, 1, -1, (n, k) -> blocks.matrixElement(n + 1, k + 1).divide(2));
  }
}
