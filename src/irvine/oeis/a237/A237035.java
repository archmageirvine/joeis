package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237035 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237035 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237035() {
    super(3, false, 0, 0, 0, 1);
  }
}
