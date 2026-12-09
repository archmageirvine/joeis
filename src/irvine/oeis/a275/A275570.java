package irvine.oeis.a275;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A275570 Number of 7Xn 0..2 arrays with no element equal to any value at offset (-2,0) (-1,2) or (0,-2) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A275570 extends ArraySelector {

  /** Construct the sequence. */
  public A275570() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 0}, new int[] {-1, 2}, new int[] {0, -2}), 1, n -> new int[] {7, n});
  }
}
