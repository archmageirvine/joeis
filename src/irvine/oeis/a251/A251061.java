package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251061 Number of (n+1)X(4+1) 0..2 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251061 extends LambdaSequence {

  /** Construct the sequence. */
  public A251061() {
    this(new OrderedPairSumArrays(3));
  }

  private A251061(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(Math.toIntExact(n + 1), 5));
  }
}
