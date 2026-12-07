package irvine.oeis.a381;

import irvine.oeis.a120.A120973;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A381603 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A120973.
 * @author Gregory Morse
 */
public class A381603 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A381603() {
    super(new A120973());
  }
}
