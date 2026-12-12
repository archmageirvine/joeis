package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251798 Number of (n+1)X(5+1) 0..3 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251798 extends LambdaSequence {

  /** Construct the sequence. */
  public A251798() {
    this(new OrderedPairSumArrays(4));
  }

  private A251798(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(Math.toIntExact(n + 1), 6));
  }
}
