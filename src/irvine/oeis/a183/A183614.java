package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183614 1/120 the number of (n+1)X(n+1) 0..4 arrays with every 2X2 subblock containing four distinct values.
 * @author Gregory Morse
 */
public class A183614 extends ArraySelector {

  /** Construct the sequence. */
  public A183614() {
    super(1, new ColorOrbitBlockArray(5, false, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
