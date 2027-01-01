package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A293477 Composite numbers k = concat(MSD(k),x) such that k' = x', where k' is the arithmetic derivative of k.
 * @author Gregory Morse
 */
public class A293477 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    return d.compareTo(Z.ONE) > 0 && d.equals(Functions.ARD.z(n % Z.TEN.pow(Functions.DIGIT_LENGTH.i(n) - 1).longValueExact()));
  }
}
