package irvine.oeis.a392;

import irvine.oeis.a393.A393888;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A392379 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A393888.
 * @author Gregory Morse
 */
public class A392379 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A392379() {
    super(new A393888());
  }
}
