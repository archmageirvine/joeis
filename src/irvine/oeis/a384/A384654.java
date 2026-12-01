package irvine.oeis.a384;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384654 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A384650.
 * @author Gregory Morse
 */
public class A384654 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384654() {
    super(new A384650());
  }
}
