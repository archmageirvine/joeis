package irvine.oeis.a274;

import irvine.oeis.CanonicalOffsetColorArray;

/**
 * A274728 T(n,k)=Number of nXk 0..2 arrays with no element equal to any value at offset (-1,-2) (-2,-1) or (-1,0) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A274728 extends CanonicalOffsetColorArray {

  /** Construct the sequence. */
  public A274728() {
    super(1, 1, 1, new int[] {-2, -1}, new int[] {-1, -2}, new int[] {-1, 0});
  }
}
