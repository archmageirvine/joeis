package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A361078 Numbers k for which k = gcd(k', k"), where k' is the arithmetic derivative of k (A003415) and k" is the second derivative of k (A068346).
 * @author Gregory Morse
 */
public class A361078 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    return !d.isZero() && d.mod(n) == 0 && d.gcd(Functions.ARD.z(d)).equals(Z.valueOf(n));
  }
}
