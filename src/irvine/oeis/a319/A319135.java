package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A319135 Irregular triangle read by rows in which row n lists the positive divisors of n that are &lt;= sqrt(n) in decreasing order.
 * @author Gregory Morse
 */
public class A319135 extends DivisorRows {

  /** Construct the sequence. */
  public A319135() {
    super(1, 1, n -> reverse(filter(divisors(n), d -> d.square().compareTo(Z.valueOf(n)) <= 0)));
  }
}
