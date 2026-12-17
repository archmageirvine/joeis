package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251291 Number of (n+1)X(7+1) 0..1 arrays with every 2X2 subblock having a single 1 or two 1s on the same edge or main diagonally.
 * @author Gregory Morse
 */
public class A251291 extends ArraySelector {

  /** Construct the sequence. */
  public A251291() {
    super(1, new BlockConstraintArray(1, 2, 2, 2, Rule.SINGLE_OR_PAIR, false, false, 1), 1, n -> new int[] {n + 1, 8});
  }
}
