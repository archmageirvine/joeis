package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251332 Number of (n+1) X (5+1) 0..2 arrays with every 2 X 2 subblock summing to 2 4 or 6.
 * @author Gregory Morse
 */
public class A251332 extends ArraySelector {

  /** Construct the sequence. */
  public A251332() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM, false, 2, 4, 6), 1, n -> new int[] {n + 1, 6});
  }
}
