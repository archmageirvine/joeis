package irvine.oeis.a275;

import irvine.oeis.CanonicalOffsetColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A275136 Number of 7 X n 0..2 arrays with no element equal to any value at offset (-2,-2) (-1,0) or (-1,1) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A275136 extends ArraySelector {

  /** Construct the sequence. */
  public A275136() {
    super(1, new CanonicalOffsetColorArray(1, 1, 1, new int[] {-2, 2}, new int[] {-1, -1}, new int[] {-1, 0}), 1, n -> new int[] {7, n});
  }
}
