package irvine.oeis.a204;

import irvine.oeis.ConstantPermanentArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204706 Number of (n+1)X(n+1) 0..1 arrays with the permanents of all 2X2 subblocks equal and nonzero.
 * @author Gregory Morse
 */
public class A204706 extends ArraySelector {

  /** Construct the sequence. */
  public A204706() {
    super(1, new ConstantPermanentArray(1, 1, 1, 2), 1, n -> new int[] {n + 1, n + 1});
  }
}
