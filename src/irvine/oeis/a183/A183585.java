package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183585 1/24 the number of (n+1) X (n+1) 0..3 arrays with every 2 X 2 subblock containing exactly three distinct values.
 * values.
 * @author Gregory Morse
 */
public class A183585 extends ArraySelector {

  /** Construct the sequence. */
  public A183585() {
    super(1, new ColorOrbitBlockArray(4, false, 3), 1, n -> new int[] {n + 1, n + 1});
  }
}
