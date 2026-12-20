package irvine.oeis.a236;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a054.A054723;

/**
 * A236485 Primes p such that gpf(lpf(m)-1) = gpf(gpf(m)-1), where m = 2^p-1 is Mersenne composite.
 * @author Georg Fischer
 */
public class A236485 extends FilterSequence {

  /** Construct the sequence. */
  public A236485() {
    super(1, new A054723(), p -> {
      final Z[] f = Jaguar.factor(Z.TWO.pow(p).subtract(1)).toZArray();
      return Functions.GPF.z(f[0].subtract(1)).equals(Functions.GPF.z(f[f.length - 1].subtract(1)));
    });
  }
}
