package irvine.oeis.a384;

import irvine.oeis.a143.A143500;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384580 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A143500.
 * @author Gregory Morse
 */
public class A384580 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384580() {
    super(new A143500());
  }
}
