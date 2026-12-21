package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191890 Ordered sequence of nonnegative differences c*f-d*g, where f and g are positive Fibonacci numbers (A000045) and {c,d}={3,5}.
 * @author Gregory Morse
 */
public class A191890 extends UnionSequence {

  /** Construct the sequence. */
  public A191890() {
    super(1, new A191888(), new A191889());
  }
}
