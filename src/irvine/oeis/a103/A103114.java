package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A103114 a(n) = abs( f(Fibonacci(n)) - Fibonacci(f(n)) ), where f(n) = n-2 if (n mod 3) = 0, f(n) = n+2 if (n mod 3) = 1, otherwise f(n) = n.
 * @author Gregory Morse
 */
public class A103114 extends LambdaSequence {

  /** Construct the sequence. */
  public A103114() {
    super(1, n ->
      (Functions.FIBONACCI.z(n).mod(Z.THREE).isZero() ? Functions.FIBONACCI.z(n)
        .subtract(2) : (Functions.FIBONACCI.z(n).mod(Z.THREE).isOne() ? Functions.FIBONACCI.z(n)
        .add(2) : Functions.FIBONACCI.z(n))).subtract(Functions.FIBONACCI.z(Z.valueOf(n)
        .mod(Z.THREE).isZero() ? Z.valueOf(n).subtract(2) : (Z.valueOf(n)
        .mod(Z.THREE).isOne() ? Z.valueOf(n).add(2) : Z.valueOf(n)))).abs());
  }
}
