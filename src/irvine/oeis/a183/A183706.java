package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183706 Number of (n+1) X 6 0..3 arrays with every 2X2 subblock nonsingular.
 * @author Gregory Morse
 */
public class A183706 extends ArraySelector {

  /** Construct the sequence. */
  public A183706() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.NONSINGULAR, false), 1, n -> new int[] {n + 1, 6});
  }
}
