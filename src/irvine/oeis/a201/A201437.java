package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201437
 * @author Gregory Morse
 */
public class A201437 extends ArraySelector {

  /** Construct the sequence. */
  public A201437() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 6});
  }
}
