package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204872 Number of (n+1)X5 0..3 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204872 extends ArraySelector {

  /** Construct the sequence. */
  public A204872() {
    super(1, new ConstantPermanentArray(1, 1, 1, 4), 1, n -> new int[] {n + 1, 5});
  }
}
