package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251327 Number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock summing to 2 4 or 6.
 * @author Gregory Morse
 */
public class A251327 extends ArraySelector {

  /** Construct the sequence. */
  public A251327() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM, false, 2, 4, 6), 1, n -> new int[] {n + 1, n + 1});
  }
}
