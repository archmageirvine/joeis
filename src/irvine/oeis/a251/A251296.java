package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251296 Number of (n+1)X(4+1) 0..3 arrays with every 2X2 subblock summing to 3 6 or 9.
 * @author Gregory Morse
 */
public class A251296 extends ArraySelector {

  /** Construct the sequence. */
  public A251296() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SUM, false, 3, 6, 9), 1, n -> new int[] {n + 1, 5});
  }
}
