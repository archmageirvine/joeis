package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322375 a(n) = A318366(A025487(n)).
 * @author Gregory Morse
 */
public class A322375 extends SimpleTransformSequence {

  private static Z sum(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    long omega = 0;
    Z divisors = Z.ONE;
    Z variance = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      final long e = fs.getExponent(p);
      omega += e;
      divisors = divisors.multiply(e + 1);
      variance = variance.add(Z.valueOf(e).multiply(e + 2));
    }
    // A uniform divisor has independent exponents in [0,e]. The sum
    // of their variances is variance / 12; their mean is omega / 2.
    return divisors.multiply(Z.valueOf(omega).square().multiply(3).subtract(variance)).divide(12);
  }

  /** Construct the sequence. */
  public A322375() {
    super(1, new A025487(), A322375::sum);
  }
}
