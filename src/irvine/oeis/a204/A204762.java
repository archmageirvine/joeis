package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204762 Number of (n+1) X 8 0..5 arrays with the permanents of all 2 X 2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204762 extends ArraySelector {

  /** Construct the sequence. */
  public A204762() {
    super(1, new ConstantPermanentArray(1, 1, 1, 6), 1, n -> new int[] {n + 1, 8});
  }
}
