package irvine.oeis.a101;

import irvine.oeis.a000.A000045;
import irvine.oeis.a051.A051034;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A101422 Minimal number of primes needed to sum to Fibonacci(n).
 * @author Gregory Morse
 */
public class A101422 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A101422() {
    super(3, new A051034(), new A000045());
  }
}
