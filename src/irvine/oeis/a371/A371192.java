package irvine.oeis.a371;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371192 A variant of the arithmetic derivative with a(prime(k)) = Fibonacci(k) and a(u*v) = a(u)*v + u*a(v).
 * @author Gregory Morse
 */
public class A371192 extends LambdaSequence {

  /** Construct the sequence. */
  public A371192() {
    super(0, A371192::derivative);
  }

  private static Z derivative(final long n) {
    if (n <= 1) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(n);
    final Z nn = Z.valueOf(n);
    Z sum = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      sum = sum.add(nn.divide(p).multiply(fs.getExponent(p)).multiply(Functions.FIBONACCI.z(Functions.PRIME_PI.z(p))));
    }
    return sum;
  }
}
