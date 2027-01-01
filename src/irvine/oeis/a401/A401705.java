package irvine.oeis.a401;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401705 a(n) is a unitary divisor d of n with gcd(d, sigma(d)) = 1 constructed by the algorithm B in Pollack &amp; Pomerance "Prime-Perfect Numbers" paper. See comments for the description.
 * @author Gregory Morse
 */
public class A401705 extends LambdaSequence {

  /** Construct the sequence. */
  public A401705() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final Z[] primes = fs.toZArray();
      Z d = Z.ONE;
      for (int k = primes.length - 1; k >= 0; --k) {
        final Z u = primes[k].pow(fs.getExponent(primes[k])).multiply(d);
        if (u.gcd(Functions.SIGMA1.z(u)).equals(Z.ONE)) {
          d = u;
        }
      }
      return d;
    });
  }
}
