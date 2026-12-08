package irvine.oeis.a202;

import irvine.oeis.EqualMarginMatrix;
import irvine.oeis.triangle.LambdaArray;

/**
 * A202686 T(n,k)=Number of nXk 0..3 arrays with row sums equal and column sums equal.
 * @author Gregory Morse
 */
public class A202686 extends LambdaArray {

  /** Construct the sequence. */
  public A202686() {
    super(1, 1, 1, -1, (n, k) -> EqualMarginMatrix.count(n, k, 3));
  }
}
