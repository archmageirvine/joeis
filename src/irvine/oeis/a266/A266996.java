package irvine.oeis.a266;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A266996 Number of 4Xn arrays containing n copies of 0..4-1 with no element 1 greater than its west, northeast or northwest neighbor modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A266996 extends LambdaSequence {

  /** Construct the sequence. */
  public A266996() {
    super(1, new BalancedDirectionalStrips(4, Rule.NOT_NEXT, Direction.WEST, Direction.NORTHEAST, Direction.NORTHWEST)::count);
  }
}
