package irvine.oeis.a176;

import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000070;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A176206 Irregular triangle T(n,k) (n &gt;= 1, k &gt;= 1) read by rows: row n has length A000070(n-1) and every column k gives the positive integers.
 * @author Gregory Morse
 */
public class A176206 extends RepeatedColumns {

  /** Construct the sequence. */
  public A176206() {
    super(1, new A000070(), new A000027());
  }
}
