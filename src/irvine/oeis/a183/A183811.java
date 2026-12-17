package irvine.oeis.a183;

import irvine.oeis.array.NonreflectingBlockArray;

/**
 * A183811 T(n,k)=1/16 the number of (n+1)X(k+1) binary arrays with no 2X2 subblock being a reflection across the shared element pair of any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A183811 extends NonreflectingBlockArray {

  /** Construct the sequence. */
  public A183811() {
    super(2);
  }
}
