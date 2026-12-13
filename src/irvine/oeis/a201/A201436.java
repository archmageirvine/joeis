package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201436 Number of zero-sum -5..5 arrays of n elements with first through fourth differences also in -5..5.
 * @author Gregory Morse
 */
public class A201436 extends ArraySelector {

  /** Construct the sequence. */
  public A201436() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 5});
  }
}
