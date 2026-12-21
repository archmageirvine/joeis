package irvine.oeis.a340;

import irvine.oeis.a000.A000070;
import irvine.oeis.a024.A024916;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A340531 Irregular triangle read by rows T(n,k), (n &gt;= 1, k &gt;= 1), in which row n has length is A000070(n-1) and every column k is A024916, the sum of all divisors of all numbers &lt;= n.
 * @author Gregory Morse
 */
public class A340531 extends RepeatedColumns {

  /** Construct the sequence. */
  public A340531() {
    super(1, new A000070(), new A024916());
  }
}
