package irvine.oeis.a384;

import irvine.oeis.a143.A143501;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384581 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A143501.
 * @author Gregory Morse
 */
public class A384581 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384581() {
    super(new A143501());
  }
}
