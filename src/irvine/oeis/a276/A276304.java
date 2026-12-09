package irvine.oeis.a276;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A276304 Number of 7Xn 0..2 arrays with no element equal to any value at offset (-2,-1) (-1,1) or (0,-1) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A276304 extends ArraySelector {

  /** Construct the sequence. */
  public A276304() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 1}, new int[] {-1, -1}, new int[] {0, -1}), 1, n -> new int[] {7, n});
  }
}
