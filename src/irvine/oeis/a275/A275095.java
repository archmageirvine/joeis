package irvine.oeis.a275;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A275095 Number of 7 X n 0..2 arrays with no element equal to any value at offset (0,-2) (-1,-2) or (-2,-1) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A275095 extends ArraySelector {

  /** Construct the sequence. */
  public A275095() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 1}, new int[] {-1, 2}, new int[] {0, -2}), 1, n -> new int[] {7, n});
  }
}
