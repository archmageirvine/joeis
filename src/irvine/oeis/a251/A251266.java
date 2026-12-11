package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251266 Number of (n+1)X(6+1) 0..1 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251266 extends LambdaSequence {

  /** Construct the sequence. */
  public A251266() {
    this(new OrderedPairSumArrays(2));
  }

  private A251266(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(Math.toIntExact(n + 1), 7));
  }
}
