package irvine.oeis.a381;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A381567 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A381568.
 * @author Gregory Morse
 */
public class A381567 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A381567() {
    super(new A381568());
  }
}
