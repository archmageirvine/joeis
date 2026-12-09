package irvine.oeis.a274;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A274722 Number of n X n 0..2 arrays with no element equal to any value at offset (-1,-2), (-2,-1) or (-1,0) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A274722 extends ArraySelector {

  /** Construct the sequence. */
  public A274722() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 1}, new int[] {-1, 0}, new int[] {-1, 2}), 1, n -> new int[] {n, n});
  }
}
