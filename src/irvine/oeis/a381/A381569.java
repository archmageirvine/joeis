package irvine.oeis.a381;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A381569 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A381570.
 * @author Gregory Morse
 */
public class A381569 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A381569() {
    super(new A381570());
  }
}
