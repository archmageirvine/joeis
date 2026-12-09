package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183592 1/24 of the number of (n+1) X 8 0..3 arrays with every 2 X 2 subblock containing exactly three distinct values.
 * values.
 * @author Gregory Morse
 */
public class A183592 extends ArraySelector {

  /** Construct the sequence. */
  public A183592() {
    super(1, new ColorOrbitBlockArray(4, false, 3), 1, n -> new int[] {n + 1, 8});
  }
}
