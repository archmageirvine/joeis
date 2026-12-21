package irvine.oeis.a195;

import irvine.oeis.a001.A001318;
import irvine.oeis.triangle.ShiftedColumns;

/**
 * A195310 Triangle read by rows with T(n,k) = n - A001318(k), n &gt;= 1, k &gt;= 1, if (n - A001318(k)) &gt;= 0.
 * @author Gregory Morse
 */
public class A195310 extends ShiftedColumns {

  /** Construct the sequence. */
  public A195310() {
    super(1, new A001318().skip(1));
  }
}
