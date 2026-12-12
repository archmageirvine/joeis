package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204783 Number of (n+1) X (n+1) 0..7 arrays with the permanents of all 2 X 2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204783 extends ArraySelector {

  /** Construct the sequence. */
  public A204783() {
    super(1, new ConstantPermanentArray(1, 1, 1, 8), 1, n -> new int[] {n + 1, n + 1});
  }
}
