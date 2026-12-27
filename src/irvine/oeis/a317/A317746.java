package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A317746 Irregular triangle read by rows in which row n lists the divisors k of n such that k^n + n^k == 0 (mod k + n).
 * @author Gregory Morse
 */
public class A317746 extends DivisorRows {

  /** Construct the sequence. */
  public A317746() {
    super(1, 1, n -> filter(divisors(n), d -> d.modPow(Z.valueOf(n), d.add(n)).add(Z.valueOf(n).modPow(d, d.add(n))).mod(d.add(n)).isZero()));
  }
}
