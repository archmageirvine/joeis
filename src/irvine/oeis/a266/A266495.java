package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266495 Number of 4 X n arrays containing n copies of 0..4-1 with no element 1 greater than its north, west, northwest or northeast neighbor modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266495 extends LambdaSequence {

  /** Construct the sequence. */
  public A266495() {
    super(1, new BalancedDirectionalStrips(4, Rule.NOT_NEXT, Direction.NORTH, Direction.WEST, Direction.NORTHWEST, Direction.NORTHEAST)::count);
  }
}
