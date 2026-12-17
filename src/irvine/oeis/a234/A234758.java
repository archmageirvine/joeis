package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234758 Number of (n+1) X (6+1) 0..3 arrays with 2 X 2 edge jumps all no more than +1 in one of the clockwise or counterclockwise directions or both.
 * @author Gregory Morse
 */
public class A234758 extends ArraySelector {

  /** Construct the sequence. */
  public A234758() {
    super(1, new BlockConstraintArray(1, 2, 2, 4, Rule.BOUNDED_RISE_DIRECTIONS, false, true, 1, 2), 1, n -> new int[] {n + 1, 7});
  }
}
