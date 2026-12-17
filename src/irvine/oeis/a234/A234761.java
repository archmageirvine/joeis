package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234761 Number of (n+1)X(n+1) 0..3 arrays with 2X2 edge jumps all no more than +1 in one of the clockwise or counterclockwise directions but not both.
 * @author Gregory Morse
 */
public class A234761 extends ArraySelector {

  /** Construct the sequence. */
  public A234761() {
    super(1, new BlockConstraintArray(1, 2, 2, 4, Rule.BOUNDED_RISE_DIRECTIONS, false, false, 1), 1, n -> new int[] {n + 1, n + 1});
  }
}
