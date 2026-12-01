package irvine.oeis.a384;

import irvine.oeis.a143.A143426;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384626 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A143426.
 * @author Gregory Morse
 */
public class A384626 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384626() {
    super(new A143426());
  }
}
