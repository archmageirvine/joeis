package irvine.oeis.a340;

import irvine.oeis.a000.A000070;
import irvine.oeis.a006.A006218;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A340530 Irregular triangle read by rows T(n,k) in which row n has length is A000070(n-1) and every column k is A006218, (n &gt;= 1, k &gt;= 1).
 * @author Gregory Morse
 */
public class A340530 extends RepeatedColumns {

  /** Construct the sequence. */
  public A340530() {
    super(1, new A000070(), new A006218().skip(1));
  }
}
