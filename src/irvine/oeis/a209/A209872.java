package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A209872 Numbers whose Schwarzian arithmetic derivative is an integer.
 * @author Gregory Morse
 */
public class A209872 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    if (d.compareTo(Z.ONE) <= 0) {
      return false;
    }
    final Z b = Functions.ARD.z(d);
    final Z num = d.multiply2().multiply(Functions.ARD.z(b)).subtract(b.square().multiply(3));
    return num.signum() != 0 && num.mod(d.square().multiply2()).isZero();
  }
}
