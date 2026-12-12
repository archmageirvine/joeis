package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A251268 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251268 extends LambdaArray {

  /** Construct the sequence. */
  public A251268() {
    this(new OrderedPairSumArrays(2));
  }

  private A251268(final OrderedPairSumArrays counter) {
    super(1, 1, 1, -1, (n, k) -> counter.count(n + 1, k + 1));
  }
}
