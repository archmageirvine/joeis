package irvine.oeis.a378;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378182 Sum of row n of A378180.
 * @author Gregory Morse
 */
public class A378182 extends LambdaSequence {

  /** Construct the sequence. */
  public A378182() {
    super(1, A378182::sum);
  }

  private static Z sum(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    int degree = 0;
    for (final Z p : primes) {
      degree += fs.getExponent(p);
    }
    if (degree == 0) {
      return Z.ZERO;
    }
    final Z[] coeff = new Z[degree];
    Arrays.fill(coeff, Z.ZERO);
    coeff[0] = Z.ONE;
    for (final Z p : primes) {
      for (int j = 1; j < degree; ++j) {
        coeff[j] = coeff[j].add(p.multiply(coeff[j - 1]));
      }
    }
    return Arrays.stream(coeff).reduce(Z.ZERO, Z::add);
  }
}
