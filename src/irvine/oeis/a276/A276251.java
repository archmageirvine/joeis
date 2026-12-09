package irvine.oeis.a276;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A276251 Number of 5Xn 0..2 arrays with no element equal to any value at offset (-2,-1) (-1,1) or (0,-2) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A276251 extends ArraySelector {

  /** Construct the sequence. */
  public A276251() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, -1}, new int[] {-1, 1}, new int[] {0, -2}), 1, n -> new int[] {5, n});
  }
}
