package irvine.oeis.a183;

import irvine.oeis.array.NonreflectingBlockArray;

/**
 * A183819 T(n,k)=1/81 the number of (n+1)X(k+1) 0..2 arrays with no 2X2 subblock being a reflection across the shared element pair of any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A183819 extends NonreflectingBlockArray {

  /** Construct the sequence. */
  public A183819() {
    super(3);
  }
}
