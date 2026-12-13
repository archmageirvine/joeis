package irvine.oeis.a359;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359612 Largest prime factor with minimal exponent in canonical prime factorization of n.
 * @author Gregory Morse
 */
public class A359612 extends LambdaSequence {

  private static Z largest(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int e = fs.minExponent();
    final Z[] p = fs.toZArray();
    for (int k = p.length - 1; k >= 0; --k) {
      if (fs.getExponent(p[k]) == e) {
        return p[k];
      }
    }
    throw new IllegalStateException();
  }

  /** Construct the sequence. */
  public A359612() {
    super(2, A359612::largest);
  }
}
