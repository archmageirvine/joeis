package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233992 Number of (n+1) X (3+1) 0..6 arrays with every 2 X 2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 18.
 * @author Gregory Morse
 */
public class A233992 extends ArraySelector {

  /** Construct the sequence. */
  public A233992() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.ALL_ABS, false, 18), 1, n -> new int[] {n + 1, 4});
  }
}
