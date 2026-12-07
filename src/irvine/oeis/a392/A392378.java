package irvine.oeis.a392;

import irvine.oeis.a242.A242003;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A392378 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of B(x)^k, where B(x) is the g.f. of A242003.
 * @author Gregory Morse
 */
public class A392378 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A392378() {
    super(new A242003());
  }
}
