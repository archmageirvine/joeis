package irvine.oeis.a183;

import irvine.oeis.array.NonreflectingBlockArray;

/**
 * A183827 T(n,k)=1/256 the number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock being a reflection across the shared element pair of any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A183827 extends NonreflectingBlockArray {

  /** Construct the sequence. */
  public A183827() {
    super(4);
  }
}
