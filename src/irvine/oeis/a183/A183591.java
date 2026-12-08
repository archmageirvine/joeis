package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183591 1/24 the number of (n+1)X7 0..3 arrays with every 2X2 subblock containing exactly three distinct values.
 * @author Gregory Morse
 */
public class A183591 extends ArraySelector {

  /** Construct the sequence. */
  public A183591() {
    super(1, new ColorOrbitBlockArray(4, false, 3), 1, n -> new int[] {n + 1, 7});
  }
}
