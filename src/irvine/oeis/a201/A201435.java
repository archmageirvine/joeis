package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201435
 * @author Gregory Morse
 */
public class A201435 extends ArraySelector {

  /** Construct the sequence. */
  public A201435() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 4});
  }
}
