package irvine.oeis.a275;

import irvine.oeis.CanonicalOffsetColorArray;

/**
 * A275266 T(n,k)=Number of nXk 0..2 arrays with no element equal to any value at offset (-2,-1) (-2,1) or (-1,-1) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A275266 extends CanonicalOffsetColorArray {

  /** Construct the sequence. */
  public A275266() {
    super(1, 1, 1, new int[] {-2, -1}, new int[] {-2, 1}, new int[] {-1, -1});
  }
}
