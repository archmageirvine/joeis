package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233873 Number of (n+1)X(5+1) 0..7 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 21.
 * @author Gregory Morse
 */
public class A233873 extends ArraySelector {

  /** Construct the sequence. */
  public A233873() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.ALL_ABS, false, 21), 1, n -> new int[] {n + 1, 6});
  }
}
