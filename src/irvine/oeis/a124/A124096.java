package irvine.oeis.a124;

import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A124096 Primes p that divide Fibonacci[(p+1)/3].
 * @author Gregory Morse
 */
public class A124096 extends FilterSequence {

  /** Construct the sequence. */
  public A124096() {
    super(1, new A000040(), n -> n.mod(3) == 2 && Fibonacci.fibonacci(n.add(1).divide(3), n).isZero());
  }
}
