package irvine.oeis.a379;

import irvine.oeis.a110.A110447;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A379598 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A110447.
 * @author Gregory Morse
 */
public class A379598 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A379598() {
    super(new A110447());
  }
}
