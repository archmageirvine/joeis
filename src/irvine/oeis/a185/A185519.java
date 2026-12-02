package irvine.oeis.a185;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185519 Number of (n+1)X8 0..2 arrays with every 2X2 subblock singular.
 * @author Gregory Morse
 */
public class A185519 extends ArraySelector {

  /** Construct the sequence. */
  public A185519() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SINGULAR, false), 1, n -> new int[] {n + 1, 8});
  }
}
