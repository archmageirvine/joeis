package irvine.oeis.a186;

import irvine.oeis.MonotoneSquareSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186836 Number of (n+2)X7 binary arrays with 3X3 subblock sums nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A186836 extends ArraySelector {

  /** Construct the sequence. */
  public A186836() {
    super(1, new MonotoneSquareSumArray(1, 1, 1, 2), 1, n -> new int[] {n + 2, 7});
  }
}
