package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266573 Number of 3Xn arrays containing n copies of 0..3-1 with no element 1 greater than its northwest or southwest neighbor modulo 3 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266573 extends LambdaSequence {

  /** Construct the sequence. */
  public A266573() {
    super(1, new BalancedDirectionalStrips(3, Rule.NOT_NEXT, Direction.NORTHWEST, Direction.SOUTHWEST)::count);
  }
}
