package irvine.oeis.a107;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a014.A014261;

/**
 * A107077 Odd-digit products of three odd-digit primes p*q*r.
 * @author Gregory Morse
 */
public class A107077 extends FilterSequence {

  /** Construct the sequence. */
  public A107077() {
    super(1, new A014261(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      if (fs.bigOmega() != 3) {
        return false;
      }
      for (final Z p : fs.toZArray()) {
        if (!A014261.isOddDigits(p.longValueExact())) {
          return false;
        }
      }
      return true;
    });
  }
}
