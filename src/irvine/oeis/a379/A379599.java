package irvine.oeis.a379;

import irvine.oeis.a088.A088714;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A379599 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A088714.
 * @author Gregory Morse
 */
public class A379599 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A379599() {
    super(new A088714());
  }
}
