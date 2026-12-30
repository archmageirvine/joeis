package irvine.oeis.a284;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A284255 Largest divisor of n such that all its prime factors are less than the square of the smallest prime factor of n, a(1) = 1.
 * @author Gregory Morse
 */
public class A284255 extends LambdaSequence {

  /** Construct the sequence. */
  public A284255() {
    super(1, n -> {
      final Z limit = Functions.LPF.z(n).square();
      final FactorSequence fs = Jaguar.factor(n);
      Z prod = Z.ONE;
      for (final Z p : fs.toZArray()) {
        if (p.compareTo(limit) < 0) {
          prod = prod.multiply(p.pow(fs.getExponent(p)));
        }
      }
      return prod;
    });
  }
}
