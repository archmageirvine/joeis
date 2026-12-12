package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209913 T(n,k)=Half the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having two or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209913 extends LambdaArray {

  /** Construct the sequence. */
  public A209913() {
    this(new BlockConstraintArray(1, 1, 1, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 2, 4));
  }

  private A209913(final BlockConstraintArray blocks) {
    super(1, 1, 1, -1, (n, k) -> blocks.matrixElement(n + 1, k + 1).divide(2));
  }
}
