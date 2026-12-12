package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266906 Number of 4Xn arrays containing n copies of 0..4-1 with no element 1 greater than its north, west or southwest neighbor modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266906 extends LambdaSequence {

  /** Construct the sequence. */
  public A266906() {
    super(1, new BalancedDirectionalStrips(4, Rule.NOT_NEXT, Direction.NORTH, Direction.WEST, Direction.SOUTHWEST)::count);
  }
}
