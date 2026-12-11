package irvine.oeis.a267;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267548 Number of 5Xn arrays containing n copies of 0..5-1 with no element 1 greater than its north, west or southeast neighbor modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267548 extends LambdaSequence {

  /** Construct the sequence. */
  public A267548() {
    super(1, BalancedDirectionalStrips.cellwise(5, Rule.NOT_NEXT, Direction.NORTH, Direction.WEST, Direction.SOUTHEAST)::count);
  }
}
