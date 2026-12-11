package irvine.oeis.a322;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A322267 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. (sec(x) + tan(x))^k.
 * @author Gregory Morse
 */
public class A322267 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A322267() {
    super(0, 0, 0, "(sec(x)+tan(x))^K");
  }
}
