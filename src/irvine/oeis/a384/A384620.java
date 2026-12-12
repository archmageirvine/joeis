package irvine.oeis.a384;

import irvine.oeis.a213.A213639;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384620 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of (B(x)/x)^k, where B(x) is the g.f. of A213639.
 * @author Gregory Morse
 */
public class A384620 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384620() {
    super(new A213639());
  }
}
