package irvine.oeis.a384;

import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384653 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A384649.
 * @author Gregory Morse
 */
public class A384653 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384653() {
    super(new A384649());
  }
}
