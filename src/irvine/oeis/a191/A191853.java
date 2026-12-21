package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191853 Ordered nonnegative differences c*f-d*g, where f and g are positive Fibonacci numbers (A000045) and {c,d}={1,4}.
 * @author Gregory Morse
 */
public class A191853 extends UnionSequence {

  /** Construct the sequence. */
  public A191853() {
    super(1, new A191851(), new A191852());
  }
}
