package irvine.oeis.a384;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384652 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A384145.
 * @author Gregory Morse
 */
public class A384652 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384652() {
    super(new A384145());
  }
}
