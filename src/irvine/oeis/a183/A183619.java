package irvine.oeis.a183;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183619 1/120 the number of (n+1)X7 0..4 arrays with every 2X2 subblock containing four distinct values.
 * @author Gregory Morse
 */
public class A183619 extends ArraySelector {

  /** Construct the sequence. */
  public A183619() {
    super(1, new ColorOrbitBlockArray(5, false, 4), 1, n -> new int[] {n + 1, 7});
  }
}
