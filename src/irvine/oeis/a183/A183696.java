package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183696 Number of (n+1) X 8 0..2 arrays with every 2 X 2 subblock nonsingular.
 * @author Gregory Morse
 */
public class A183696 extends ArraySelector {

  /** Construct the sequence. */
  public A183696() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.NONSINGULAR, false), 1, n -> new int[] {n + 1, 8});
  }
}
