package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237945 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237945 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237945() {
    super(3, false, -1, 0, 0, 1);
  }
}
