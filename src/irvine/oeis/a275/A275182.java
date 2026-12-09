package irvine.oeis.a275;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A275182 Number of nX7 0..2 arrays with no element equal to any value at offset (-2,-1) (-1,0) or (-1,1) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A275182 extends ArraySelector {

  /** Construct the sequence. */
  public A275182() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 1}, new int[] {-1, -1}, new int[] {-1, 0}), 1, n -> new int[] {n, 7});
  }
}
