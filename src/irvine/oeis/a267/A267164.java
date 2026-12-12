package irvine.oeis.a267;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267164 Number of 3 X n arrays containing n copies of 0..3-1 with no element 1 greater than its west, southwest or northwest neighbor modulo 3 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267164 extends LambdaSequence {

  /** Construct the sequence. */
  public A267164() {
    super(1, new BalancedDirectionalStrips(3, Rule.NOT_NEXT, Direction.WEST, Direction.SOUTHWEST, Direction.NORTHWEST)::count);
  }
}
