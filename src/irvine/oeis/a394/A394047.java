package irvine.oeis.a394;

import irvine.oeis.a393.A393889;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A394047 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A393889.
 * @author Gregory Morse
 */
public class A394047 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A394047() {
    super(new A393889());
  }
}
