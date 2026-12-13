package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201872 Number of zero-sum -7..7 arrays of n elements with first and second differences also in -7..7.
 * @author Gregory Morse
 */
public class A201872 extends ArraySelector {

  /** Construct the sequence. */
  public A201872() {
    super(1, new BoundedDifferenceWords(2), 1, n -> new int[] {n, 7});
  }
}
