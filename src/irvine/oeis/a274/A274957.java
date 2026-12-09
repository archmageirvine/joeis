package irvine.oeis.a274;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A274957 Number of nX6 0..2 arrays with no element equal to any value at offset (-1,-1) (-2,0) or (0,-2) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A274957 extends ArraySelector {

  /** Construct the sequence. */
  public A274957() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 0}, new int[] {-1, -1}, new int[] {0, -2}), 1, n -> new int[] {n, 6});
  }
}
