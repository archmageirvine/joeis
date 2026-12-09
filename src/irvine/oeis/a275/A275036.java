package irvine.oeis.a275;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A275036 Number of nX7 0..2 arrays with no element equal to any value at offset (0,-1) (-1,-2) or (-2,0) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A275036 extends ArraySelector {

  /** Construct the sequence. */
  public A275036() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 0}, new int[] {-1, -2}, new int[] {0, -1}), 1, n -> new int[] {n, 7});
  }
}
