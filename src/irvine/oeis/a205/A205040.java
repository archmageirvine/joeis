package irvine.oeis.a205;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205040 Number of (n+1)X3 0..6 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A205040 extends ArraySelector {

  /** Construct the sequence. */
  public A205040() {
    super(1, new ConstantPermanentArray(1, 1, 1, 7), 1, n -> new int[] {n + 1, 3});
  }
}
