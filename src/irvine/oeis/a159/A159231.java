package irvine.oeis.a159;

import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A159231 Primes p such that 8*p^2-2*p-1 divides Fibonacci(p).
 * @author Gregory Morse
 */
public class A159231 extends FilterSequence {

  /** Construct the sequence. */
  public A159231() {
    super(1, new A000040(), n -> Fibonacci.fibonacci(n, n.square().multiply(8).subtract(n.multiply2()).subtract(1)).isZero());
  }
}
