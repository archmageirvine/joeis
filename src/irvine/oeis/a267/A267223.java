package irvine.oeis.a267;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267223 Number of 3Xn arrays containing n copies of 0..3-1 with no element 1 greater than its west, northeast or southeast neighbor modulo 3 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267223 extends LambdaSequence {

  /** Construct the sequence. */
  public A267223() {
    super(1, new BalancedDirectionalStrips(3, Rule.NOT_NEXT, Direction.WEST, Direction.NORTHEAST, Direction.SOUTHEAST)::count);
  }
}
