package irvine.oeis.a192;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A192577 Numbers k such that the arithmetic mean of the unitary divisors of k is a prime number.
 * @author Gregory Morse
 */
public class A192577 extends FilterSequence {

  /** Construct the sequence. */
  public A192577() {
    super(1, new A000027(), k -> {
      final FactorSequence fs = Jaguar.factor(k);
      final Z[] qr = fs.unitarySigma().divideAndRemainder(fs.unitarySigma0());
      return qr[1].isZero() && qr[0].isProbablePrime();
    });
  }
}
