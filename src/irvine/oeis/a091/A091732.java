package irvine.oeis.a091;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A091732 Iphi(n): infinitary analog of Euler's phi function.
 * @author Gregory Morse
 */
public class A091732 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z product = Z.ONE;
    for (final Z p : fs.toZArray()) {
      Z power = p;
      for (int e = fs.getExponent(p); e != 0; e >>>= 1) {
        if ((e & 1) != 0) {
          product = product.multiply(power.subtract(1));
        }
        power = power.square();
      }
    }
    return product;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
