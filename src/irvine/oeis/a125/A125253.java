package irvine.oeis.a125;

import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A125253 Primes p that divide Fibonacci[(p-1)/7].
 * @author Gregory Morse
 */
public class A125253 extends FilterSequence {

  /** Construct the sequence. */
  public A125253() {
    super(1, new A000040(), n -> n.mod(7) == 1 && Fibonacci.fibonacci(n.subtract(1).divide(7), n).isZero());
  }
}
