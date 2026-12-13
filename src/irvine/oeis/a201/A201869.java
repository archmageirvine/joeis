package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201869
 * @author Gregory Morse
 */
public class A201869 extends ArraySelector {

  /** Construct the sequence. */
  public A201869() {
    super(1, new BoundedDifferenceWords(2), 1, n -> new int[] {n, 4});
  }
}
