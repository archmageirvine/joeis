package irvine.oeis.a384;

import irvine.oeis.a376.A376176;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384621 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of (B(x)/x)^k, where B(x) is the g.f. of A376176.
 * @author Gregory Morse
 */
public class A384621 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384621() {
    super(new A376176());
  }
}
