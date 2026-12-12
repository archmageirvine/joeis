package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201434
 * @author Gregory Morse
 */
public class A201434 extends ArraySelector {

  /** Construct the sequence. */
  public A201434() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 3});
  }
}
