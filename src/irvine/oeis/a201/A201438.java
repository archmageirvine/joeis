package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201438
 * @author Gregory Morse
 */
public class A201438 extends ArraySelector {

  /** Construct the sequence. */
  public A201438() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 7});
  }
}
