package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183673 Number of (n+1)X(n+1) 0..7 arrays with every 2X2 subblock summing to 14.
 * @author Gregory Morse
 */
public class A183673 extends ArraySelector {

  /** Construct the sequence. */
  public A183673() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.SUM, false, 14), 1, n -> new int[] {n + 1, n + 1});
  }
}
