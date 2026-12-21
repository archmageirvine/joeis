package irvine.oeis.a340;

import irvine.oeis.a000.A000041;
import irvine.oeis.a024.A024916;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A340423 Irregular triangle read by rows T(n,k) in which row n has length A000041(n-1) and every column k is A024916, n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A340423 extends RepeatedColumns {

  /** Construct the sequence. */
  public A340423() {
    super(1, new A000041(), new A024916());
  }
}
