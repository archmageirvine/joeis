package irvine.oeis.a394;

import irvine.oeis.a393.A393890;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A394901 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A393890.
 * @author Gregory Morse
 */
public class A394901 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A394901() {
    super(new A393890());
  }
}
