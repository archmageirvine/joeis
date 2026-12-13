package irvine.oeis.a250;

import irvine.oeis.MonotoneMaximumWindowArray;

/**
 * A250620 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with nondecreasing maximum of every two consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250620 extends MonotoneMaximumWindowArray {

  /** Construct the sequence. */
  public A250620() {
    super(1, 2, 2, 3, 2);
  }
}
