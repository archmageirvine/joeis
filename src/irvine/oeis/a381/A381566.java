package irvine.oeis.a381;

import irvine.oeis.a087.A087949;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A381566 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A087949.
 * @author Gregory Morse
 */
public class A381566 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A381566() {
    super(new A087949());
  }
}
