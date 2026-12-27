package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A371884 Irregular triangle read by rows in which row n &gt;= 2 lists the divisors d of n such that d^n mod n = d.
 * @author Gregory Morse
 */
public class A371884 extends DivisorRows {

  /** Construct the sequence. */
  public A371884() {
    super(2, 2, n -> filter(divisors(n), d -> d.modPow(Z.valueOf(n), Z.valueOf(n)).equals(d)));
  }
}
