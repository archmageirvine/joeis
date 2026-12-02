package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251376 Number of (n+1)X(3+1) 0..3 arrays with every 2X2 subblock summing to 5 6 or 7.
 * @author Gregory Morse
 */
public class A251376 extends ArraySelector {

  /** Construct the sequence. */
  public A251376() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SUM, false, 5, 6, 7), 1, n -> new int[] {n + 1, 4});
  }
}
