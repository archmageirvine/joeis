package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A259077 Non-palindromic composite numbers such that n' = [Rev(n)]', where n' is the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A259077 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    if (d.compareTo(Z.ONE) <= 0) {
      return false;
    }
    final Z r = Functions.REVERSE.z(n);
    return !r.equals(Z.valueOf(n)) && d.equals(Functions.ARD.z(r));
  }
}
