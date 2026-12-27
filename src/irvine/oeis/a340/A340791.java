package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A340791 Irregular triangle read by rows in which row n lists the positive divisors of n that are &gt;= sqrt(n) in decreasing order.
 * @author Gregory Morse
 */
public class A340791 extends DivisorRows {

  /** Construct the sequence. */
  public A340791() {
    super(1, 1, n -> reverse(filter(divisors(n), d -> d.square().compareTo(Z.valueOf(n)) >= 0)));
  }
}
