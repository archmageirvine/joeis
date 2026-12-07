package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204874 Number of (n+1)X7 0..3 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204874 extends ArraySelector {

  /** Construct the sequence. */
  public A204874() {
    super(1, new ConstantPermanentArray(1, 1, 1, 4), 1, n -> new int[] {n + 1, 7});
  }
}
