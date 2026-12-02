package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251349 Number of (n+1)X(6+1) 0..2 arrays with every 2X2 subblock summing to 3 4 or 5.
 * @author Gregory Morse
 */
public class A251349 extends ArraySelector {

  /** Construct the sequence. */
  public A251349() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM, false, 3, 4, 5), 1, n -> new int[] {n + 1, 7});
  }
}
