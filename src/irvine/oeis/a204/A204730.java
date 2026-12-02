package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204730 Number of (n+1)X7 0..4 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204730 extends ArraySelector {

  /** Construct the sequence. */
  public A204730() {
    super(1, new ConstantPermanentArray(1, 1, 1, 5), 1, n -> new int[] {n + 1, 7});
  }
}
