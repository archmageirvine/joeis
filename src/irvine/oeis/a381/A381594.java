package irvine.oeis.a381;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A381594 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A381601.
 * @author Gregory Morse
 */
public class A381594 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A381594() {
    super(new A381601());
  }
}
