package irvine.oeis.a340;

import irvine.oeis.a000.A000041;
import irvine.oeis.a006.A006218;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A340529 Irregular triangle read by rows T(n,k), (n &gt;= 1, k &gt;= 1), in which row n has length A000041(n-1) and every column k is A006218.
 * @author Gregory Morse
 */
public class A340529 extends RepeatedColumns {

  /** Construct the sequence. */
  public A340529() {
    super(1, new A000041(), new A006218().skip(1));
  }
}
