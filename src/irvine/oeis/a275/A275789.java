package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000203;
import irvine.oeis.a001.A001177;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275789 Least k such that sigma(n) divides Fibonacci(k) (k &gt; 0).
 * @author Gregory Morse
 */
public class A275789 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275789() {
    super(1, DirectSequence.forceCreate(1, new A001177()), new A000203());
  }
}
