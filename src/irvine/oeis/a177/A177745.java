package irvine.oeis.a177;

import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A177745 Semiprimes k that divide Fibonacci(k+1).
 * @author Gregory Morse
 */
public class A177745 extends FilterSequence {

  /** Construct the sequence. */
  public A177745() {
    super(1, new A001358(), n -> Fibonacci.fibonacci(n.add(1), n).isZero());
  }
}
