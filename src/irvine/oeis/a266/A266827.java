package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266827 Number of 4Xn arrays containing n copies of 0..4-1 with no element 1 greater than its north, west, northwest or southwest neighbor modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266827 extends LambdaSequence {

  /** Construct the sequence. */
  public A266827() {
    super(1, new BalancedDirectionalStrips(4, Rule.NOT_NEXT, Direction.NORTH, Direction.WEST, Direction.NORTHWEST, Direction.SOUTHWEST)::count);
  }
}
