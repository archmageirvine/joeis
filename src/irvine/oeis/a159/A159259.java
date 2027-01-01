package irvine.oeis.a159;

import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A159259 Positive numbers n such that 8*n^2-2*n-1 divides Fibonacci(n).
 * @author Gregory Morse
 */
public class A159259 extends FilterSequence {

  /** Construct the sequence. */
  public A159259() {
    super(1, new A000027(), n -> Fibonacci.fibonacci(n, n.square().multiply(8).subtract(n.multiply2()).subtract(1)).isZero());
  }
}
