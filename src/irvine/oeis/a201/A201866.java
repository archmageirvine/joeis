package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201866 Number of zero-sum -1..1 arrays of n elements with first and second differences also in -1..1.
 * @author Gregory Morse
 */
public class A201866 extends ArraySelector {

  /** Construct the sequence. */
  public A201866() {
    super(1, new BoundedDifferenceWords(2), 1, n -> new int[] {n, 1});
  }
}
