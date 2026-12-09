package irvine.oeis.a181;

import irvine.oeis.triangle.TwoRowCompositionExtremeTriangle;

/**
 * A181365 Triangle read by rows: T(n,k) is the number of 2-compositions of n having least entry equal to k (n &gt;= 1; 0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A181365 extends TwoRowCompositionExtremeTriangle {

  /** Construct the sequence. */
  public A181365() {
    super(false);
  }
}
