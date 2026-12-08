package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183590 1/24 the number of (n+1)X6 0..3 arrays with every 2X2 subblock containing exactly three distinct values.
 * @author Gregory Morse
 */
public class A183590 extends ArraySelector {

  /** Construct the sequence. */
  public A183590() {
    super(1, new ColorOrbitBlockArray(4, false, 3), 1, n -> new int[] {n + 1, 6});
  }
}
