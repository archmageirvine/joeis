package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251058 Number of (n+1)X(n+1) 0..2 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251058 extends LambdaSequence {

  /** Construct the sequence. */
  public A251058() {
    this(new OrderedPairSumArrays(3));
  }

  private A251058(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(Math.toIntExact(n + 1), Math.toIntExact(n + 1)));
  }
}
