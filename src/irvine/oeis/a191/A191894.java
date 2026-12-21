package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191894 Ordered sequence of nonnegative differences c*f-d*g, where f and g are positive Fibonacci numbers (A000045) and {c,d}={4,5}.
 * @author Gregory Morse
 */
public class A191894 extends UnionSequence {

  /** Construct the sequence. */
  public A191894() {
    super(1, new A191892(), new A191893());
  }
}
