package irvine.oeis.a292;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A292717 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. -log(1 - x)/(1 - x)^k.
 * @author Gregory Morse
 */
public class A292717 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A292717() {
    super(0, 0, 0, "-log(1-x)/(1-x)^K");
  }
}
