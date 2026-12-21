package irvine.oeis.a340;

import irvine.oeis.a000.A000027;
import irvine.oeis.a014.A014153;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A340581 Irregular triangle read by rows in which row n has length A014153(n-1) and every column k lists the positive integers A000027, n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A340581 extends RepeatedColumns {

  /** Construct the sequence. */
  public A340581() {
    super(1, new A014153(), new A000027());
  }
}
