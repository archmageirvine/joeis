package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183707 Number of (n+1)X7 0..3 arrays with every 2X2 subblock nonsingular.
 * @author Gregory Morse
 */
public class A183707 extends ArraySelector {

  /** Construct the sequence. */
  public A183707() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.NONSINGULAR, false, true), 1, n -> new int[] {n + 1, 7});
  }
}
