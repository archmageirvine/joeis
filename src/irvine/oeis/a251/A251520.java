package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251520 Number of (n+1)X(4+1) 0..3 arrays with every 2X2 subblock summing to 2 3 4 5 6 7 8 9 or 10.
 * @author Gregory Morse
 */
public class A251520 extends ArraySelector {

  /** Construct the sequence. */
  public A251520() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SUM, false, 2, 3, 4, 5, 6, 7, 8, 9, 10), 1, n -> new int[] {n + 1, 5});
  }
}
