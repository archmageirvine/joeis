package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A106740 Triangle read by rows: greatest common divisors of pairs of Fibonacci numbers greater than 1: T(n, k) = gcd(Fibonacci(n), Fibonacci(k)).
 * @author Gregory Morse
 */
public class A106740 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A106740() {
    super(3, 3, 3, (n, k) -> Functions.GCD.z(Functions.FIBONACCI.z(n), Functions.FIBONACCI.z(k)));
  }
}
