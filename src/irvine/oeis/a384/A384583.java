package irvine.oeis.a384;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384583 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A384575.
 * @author Gregory Morse
 */
public class A384583 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384583() {
    super(new A384575());
  }
}
