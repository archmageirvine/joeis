package irvine.oeis.a185;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185518 Number of (n+1)X7 0..2 arrays with every 2X2 subblock singular.
 * @author Gregory Morse
 */
public class A185518 extends ArraySelector {

  /** Construct the sequence. */
  public A185518() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SINGULAR, false), 1, n -> new int[] {n + 1, 7});
  }
}
