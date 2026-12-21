package irvine.oeis.a345;

import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000217;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A345116 Irregular triangle T(n,k) read by rows in which row n has length the n-th triangular number A000217(n) and every column k lists the positive integers A000027, n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A345116 extends RepeatedColumns {

  /** Construct the sequence. */
  public A345116() {
    super(1, new A000217().skip(1), new A000027());
  }
}
