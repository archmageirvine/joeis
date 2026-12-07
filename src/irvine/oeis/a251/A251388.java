package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251388 Number of (n+1)X(6+1) 0..2 arrays with every 2X2 subblock summing to 2 3 4 5 or 6.
 * @author Gregory Morse
 */
public class A251388 extends ArraySelector {

  /** Construct the sequence. */
  public A251388() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM, false, 2, 3, 4, 5, 6), 1, n -> new int[] {n + 1, 7});
  }
}
