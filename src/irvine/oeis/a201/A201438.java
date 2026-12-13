package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201438 Number of zero-sum -7..7 arrays of n elements with first through fourth differences also in -7..7.
 * @author Gregory Morse
 */
public class A201438 extends ArraySelector {

  /** Construct the sequence. */
  public A201438() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 7});
  }
}
