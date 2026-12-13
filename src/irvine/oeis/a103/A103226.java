package irvine.oeis.a103;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A103226 Moebius function mu(n+ki) defined for the Gaussian integers. The table begins with n=k=0 and is read by antidiagonals.
 * @author Gregory Morse
 */
public class A103226 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A103226() {
    super(1, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int a, final int b) {
    final Z n = new Zi(a, b).abs();
    if (n.isZero()) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(n);
    int sign = 1;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (p.mod(4) == 1 && e == 2 && Z.valueOf(a).mod(p).isZero() && Z.valueOf(b).mod(p).isZero()) {
        continue; // Each of the two conjugate factors occurs once.
      }
      if (e > (p.mod(4) == 3 ? 2 : 1)) {
        return Z.ZERO;
      }
      sign = -sign;
    }
    return Z.valueOf(sign);
  }
}
