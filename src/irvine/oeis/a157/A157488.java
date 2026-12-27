package irvine.oeis.a157;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A157488 a(1) = 1; for n &gt; 1, a(n) = product of exponential divisors of n.
 * @author Gregory Morse
 */
public class A157488 extends LambdaSequence {

  protected A157488(final boolean complement) {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      // Each exponent of an exponential divisor divides its exponent in n.
      long count = 1;
      for (final Z p : fs.toZArray()) {
        count *= Functions.SIGMA0.l(fs.getExponent(p));
      }
      Z prod = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        final long power = count / Functions.SIGMA0.l(e) * Functions.SIGMA1.l(e);
        prod = prod.multiply(p.pow(complement ? e * fs.sigma0().longValueExact() / 2 - power : power));
      }
      return prod;
    });
  }

  /** Construct the sequence. */
  public A157488() {
    this(false);
  }
}
