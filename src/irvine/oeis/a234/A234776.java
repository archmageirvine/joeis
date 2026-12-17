package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234776 Number of (n+1)X(7+1) 0..4 arrays with 2X2 edge jumps all no more than +1 in one of the clockwise or counterclockwise directions but not both.
 * @author Gregory Morse
 */
public class A234776 extends ArraySelector {

  /** Construct the sequence. */
  public A234776() {
    super(1, new BlockConstraintArray(1, 2, 2, 5, Rule.BOUNDED_RISE_DIRECTIONS, false, false, 1), 1, n -> new int[] {n + 1, 8});
  }
}
