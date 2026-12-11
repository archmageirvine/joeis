package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A251065 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251065 extends LambdaArray {

  /** Construct the sequence. */
  public A251065() {
    this(new OrderedPairSumArrays(3));
  }

  private A251065(final OrderedPairSumArrays counter) {
    super(1, 1, 1, -1, (n, k) -> counter.count(n + 1, k + 1));
  }
}
