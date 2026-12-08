package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183621 1/120 the number of (n+1)X9 0..4 arrays with every 2X2 subblock containing four distinct values.
 * @author Gregory Morse
 */
public class A183621 extends ArraySelector {

  /** Construct the sequence. */
  public A183621() {
    super(1, new ColorOrbitBlockArray(5, false, 4), 1, n -> new int[] {n + 1, 9});
  }
}
