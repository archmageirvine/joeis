package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266923 Number of 4Xn arrays containing n copies of 0..4-1 with no element 1 greater than its north, southwest or southeast neighbor modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266923 extends LambdaSequence {

  /** Construct the sequence. */
  public A266923() {
    super(1, new BalancedDirectionalStrips(4, Rule.NOT_NEXT, Direction.NORTH, Direction.SOUTHWEST, Direction.SOUTHEAST)::count);
  }
}
