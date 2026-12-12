package irvine.oeis.a322;

import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A322268 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(x)*(sec(x) + tan(x))^k.
 * @author Gregory Morse
 */
public class A322268 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A322268() {
    super(0, 0, 0, "exp(x)*(sec(x)+tan(x))^K");
  }
}
