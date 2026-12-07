package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204838 Number of (n+1)X7 0..2 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204838 extends ArraySelector {

  /** Construct the sequence. */
  public A204838() {
    super(1, new ConstantPermanentArray(1, 1, 1, 3), 1, n -> new int[] {n + 1, 7});
  }
}
