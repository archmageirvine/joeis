package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251334 Number of (n+1)X(7+1) 0..2 arrays with every 2X2 subblock summing to 2 4 or 6.
 * @author Gregory Morse
 */
public class A251334 extends ArraySelector {

  /** Construct the sequence. */
  public A251334() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM, false, 2, 4, 6), 1, n -> new int[] {n + 1, 8});
  }
}
