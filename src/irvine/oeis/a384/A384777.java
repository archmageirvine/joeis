package irvine.oeis.a384;

import irvine.oeis.a382.A382450;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384777 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A382450.
 * @author Gregory Morse
 */
public class A384777 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384777() {
    super(new A382450());
  }
}
