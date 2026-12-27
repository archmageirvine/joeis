package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A348554 Irregular triangle read by rows: row n gives the divisors d of 2*n with 1 &lt; d &lt; 2*n, for n &gt;= 2.
 * @author Gregory Morse
 */
public class A348554 extends DivisorRows {

  /** Construct the sequence. */
  public A348554() {
    super(2, 2, n -> interior(divisors(Z.valueOf(n).multiply2()), false));
  }
}
