package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233959 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 10.
 * @author Gregory Morse
 */
public class A233959 extends ArraySelector {

  /** Construct the sequence. */
  public A233959() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.ALL_ABS, false, 10), 1, n -> new int[] {n + 1, n + 1});
  }
}
