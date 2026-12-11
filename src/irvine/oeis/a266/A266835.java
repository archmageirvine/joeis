package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266835 Number of 5Xn arrays containing n copies of 0..5-1 with no element 1 greater than its north, west or northwest neighbor modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266835 extends LambdaSequence {

  /** Construct the sequence. */
  public A266835() {
    super(1, BalancedDirectionalStrips.cellwise(5, Rule.NOT_NEXT, Direction.NORTH, Direction.WEST, Direction.NORTHWEST)::count);
  }
}
