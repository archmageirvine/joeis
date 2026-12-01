package irvine.oeis.a384;

import irvine.oeis.a162.A162661;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A384651 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A162661.
 * @author Gregory Morse
 */
public class A384651 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A384651() {
    super(new A162661());
  }
}
