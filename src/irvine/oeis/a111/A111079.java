package irvine.oeis.a111;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111079 a(n) = gcd(F(n), product{k|n,k&lt;n} F(k)), where F(k) is k-th Fibonacci number.
 * @author Gregory Morse
 */
public class A111079 extends LambdaSequence {

  /** Construct the sequence. */
  public A111079() {
    super(1, n -> {
      final Z fn = Functions.FIBONACCI.z(n);
      Z prod = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.longValueExact() < n) {
          prod = prod.multiply(Functions.FIBONACCI.z(d)).mod(fn);
        }
      }
      return fn.gcd(prod);
    });
  }
}
