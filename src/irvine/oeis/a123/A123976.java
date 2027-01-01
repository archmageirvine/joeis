package irvine.oeis.a123;

import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A123976 Numbers k such that Fibonacci(k-1) is divisible by k.
 * @author Gregory Morse
 */
public class A123976 extends FilterSequence {

  /** Construct the sequence. */
  public A123976() {
    super(1, new A000027(), n -> Fibonacci.fibonacci(n.subtract(1), n).isZero());
  }
}
