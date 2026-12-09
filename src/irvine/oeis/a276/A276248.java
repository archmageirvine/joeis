package irvine.oeis.a276;

import irvine.oeis.CanonicalOffsetColorArray;

/**
 * A276248 T(n,k)=Number of nXk 0..2 arrays with no element equal to any value at offset (-2,-1) (-1,1) or (0,-2) and new values introduced in order 0..2.
 * @author Gregory Morse
 */
public class A276248 extends CanonicalOffsetColorArray {

  /** Construct the sequence. */
  public A276248() {
    super(1, 1, 1, new int[] {-2, -1}, new int[] {-1, 1}, new int[] {0, -2});
  }
}
