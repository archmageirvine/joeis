package irvine.oeis.a336;

import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000041;
import irvine.oeis.triangle.RepeatedColumns;

/**
 * A336811 Irregular triangle read by rows T(n,k) in which the length of row n equals the partition number A000041(n-1) and every column k gives the positive integers A000027, with n &gt;= 1 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A336811 extends RepeatedColumns {

  /** Construct the sequence. */
  public A336811() {
    super(1, new A000041(), new A000027());
  }
}
