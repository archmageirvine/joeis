package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;

/**
 * A250574 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with nondecreasing maximum of every three consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250574 extends MonotoneMaximumWindowArray {

  /** Construct the sequence. */
  public A250574() {
    super(1, 3, 3, 2, 3);
  }
}
