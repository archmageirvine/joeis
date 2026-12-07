package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184770 Number of (n+1)X7 0..3 arrays with every 2X2 subblock singular.
 * @author Gregory Morse
 */
public class A184770 extends ArraySelector {

  /** Construct the sequence. */
  public A184770() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SINGULAR, false), 1, n -> new int[] {n + 1, 7});
  }
}
