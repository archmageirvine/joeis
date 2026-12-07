package irvine.oeis.a381;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A381592 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A381600.
 * @author Gregory Morse
 */
public class A381592 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A381592() {
    super(new A381600());
  }
}
