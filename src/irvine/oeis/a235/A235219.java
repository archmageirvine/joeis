package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235219 Number of (n+1)X(4+1) 0..2 arrays with 2X2 edge jumps all no more than +1 in one of the clockwise or counterclockwise directions or both.
 * @author Gregory Morse
 */
public class A235219 extends ArraySelector {

  /** Construct the sequence. */
  public A235219() {
    super(1, new BlockConstraintArray(1, 2, 2, 3, Rule.BOUNDED_RISE_DIRECTIONS, false, true, 1, 2), 1, n -> new int[] {n + 1, 5});
  }
}
