package irvine.oeis.a215;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A215011 a(n) = least k&gt;0 such that triangular(n) divides Fibonacci(k).
 * @author Gregory Morse
 */
public class A215011 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A215011() {
    super(1, new A000217().skip(1), n -> QuadraticFibonacci.rank(1, n, 1));
  }
}
